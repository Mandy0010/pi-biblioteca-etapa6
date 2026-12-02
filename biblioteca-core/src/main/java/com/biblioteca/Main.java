package com.biblioteca;

import com.biblioteca.exception.RegraNegocioException;
import com.biblioteca.model.Emprestimo;
import com.biblioteca.repository.EmprestimoRepositoryMemoria;
import com.biblioteca.repository.LivroRepositoryMemoria;
import com.biblioteca.repository.UsuarioRepositoryMemoria;
import com.biblioteca.service.CatalogoService;
import com.biblioteca.service.EmprestimoService;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;

/**
 * Testes de verificação executados via main() (sem frameworks externos).
 * Cada cenário monta um ambiente novo e relata OK/FALHA no console.
 */
public class Main {

    private static final ZoneId ZONA = ZoneId.of("America/Sao_Paulo");
    private static final LocalDate DIA_BASE = LocalDate.of(2026, 3, 2);
    private static int ok = 0;
    private static int falhas = 0;

    /** Ambiente isolado com repositórios em memória e relógio controlável. */
    private static class Ambiente {
        final LivroRepositoryMemoria livros = new LivroRepositoryMemoria();
        final UsuarioRepositoryMemoria usuarios = new UsuarioRepositoryMemoria();
        final EmprestimoRepositoryMemoria emprestimos = new EmprestimoRepositoryMemoria();
        final CatalogoService catalogo = new CatalogoService(livros, usuarios);

        EmprestimoService emDia(LocalDate dia) {
            Clock relogio = Clock.fixed(dia.atStartOfDay(ZONA).toInstant(), ZONA);
            return new EmprestimoService(livros, usuarios, emprestimos, relogio);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Testes - Sistema de Biblioteca (core) ===");

        testarCadastros();
        testarEmprestimoAluno();
        testarDevolucaoNoPrazo();
        testarMultaAluno();
        testarTetoMultaAluno();
        testarMultaProfessor();
        testarLimiteEmprestimos();
        testarLivroIndisponivel();
        testarDevolucaoSemEmprestimo();
        testarEntidadesInexistentes();

        System.out.println("-----------------------------------------------");
        System.out.printf("Resultado: %d OK, %d falha(s)%n", ok, falhas);
        if (falhas > 0) {
            System.exit(1);
        }
    }

    // ---------------- cenários ----------------

    private static void testarCadastros() {
        Ambiente a = new Ambiente();
        a.catalogo.cadastrarLivro(1, "Clean Code", "Robert C. Martin");
        a.catalogo.cadastrarUsuario(1, "Ana", "A");
        verificar("RF01 livro cadastrado e disponivel", a.livros.buscarPorId(1).get().isDisponivel());
        verificar("RF02 usuario cadastrado com perfil ALUNO",
                a.usuarios.buscarPorId(1).get().getPerfil().getNome().equals("ALUNO"));
        esperarErro("RF01 titulo vazio e rejeitado", () -> a.catalogo.cadastrarLivro(2, " ", "Autor"));
        esperarErro("RF02 tipo de usuario invalido e rejeitado", () -> a.catalogo.cadastrarUsuario(2, "Bia", "X"));
    }

    private static void testarEmprestimoAluno() {
        Ambiente a = novoAmbienteBasico();
        Emprestimo e = a.emDia(DIA_BASE).emprestar(1, 1);
        verificar("RF03 prazo do aluno = 7 dias", e.getDataPrevistaDevolucao().equals(DIA_BASE.plusDays(7)));
        verificar("RF03 livro fica indisponivel", !a.livros.buscarPorId(1).get().isDisponivel());
    }

    private static void testarDevolucaoNoPrazo() {
        Ambiente a = novoAmbienteBasico();
        a.emDia(DIA_BASE).emprestar(1, 1);
        Emprestimo e = a.emDia(DIA_BASE.plusDays(7)).devolver(1);
        verificar("RF04 devolucao no prazo sem multa", igual(e.getMulta(), "0.00"));
        verificar("RF04 livro volta a ficar disponivel", a.livros.buscarPorId(1).get().isDisponivel());
    }

    private static void testarMultaAluno() {
        Ambiente a = novoAmbienteBasico();
        a.emDia(DIA_BASE).emprestar(1, 1);
        Emprestimo e = a.emDia(DIA_BASE.plusDays(12)).devolver(1); // 5 dias de atraso
        verificar("RN aluno: 5 dias de atraso = R$ 5,00", igual(e.getMulta(), "5.00"));
    }

    private static void testarTetoMultaAluno() {
        Ambiente a = novoAmbienteBasico();
        a.emDia(DIA_BASE).emprestar(1, 1);
        Emprestimo e = a.emDia(DIA_BASE.plusDays(107)).devolver(1); // 100 dias de atraso
        verificar("RN aluno: multa limitada ao teto de R$ 20,00", igual(e.getMulta(), "20.00"));
    }

    private static void testarMultaProfessor() {
        Ambiente a = novoAmbienteBasico();
        Emprestimo e = a.emDia(DIA_BASE).emprestar(1, 2);
        verificar("RF03 prazo do professor = 15 dias", e.getDataPrevistaDevolucao().equals(DIA_BASE.plusDays(15)));
        Emprestimo d = a.emDia(DIA_BASE.plusDays(25)).devolver(1); // 10 dias de atraso
        verificar("RN professor: 10 dias de atraso = R$ 5,00", igual(d.getMulta(), "5.00"));
    }

    private static void testarLimiteEmprestimos() {
        Ambiente a = novoAmbienteBasico();
        a.catalogo.cadastrarLivro(3, "Livro 3", "Autor");
        a.catalogo.cadastrarLivro(4, "Livro 4", "Autor");
        EmprestimoService s = a.emDia(DIA_BASE);
        s.emprestar(1, 1);
        s.emprestar(3, 1);
        s.emprestar(4, 1); // 3o emprestimo do aluno: permitido
        a.catalogo.cadastrarLivro(5, "Livro 5", "Autor");
        esperarErro("RN aluno nao pode ter mais de 3 emprestimos abertos", () -> s.emprestar(5, 1));
    }

    private static void testarLivroIndisponivel() {
        Ambiente a = novoAmbienteBasico();
        EmprestimoService s = a.emDia(DIA_BASE);
        s.emprestar(1, 1);
        esperarErro("RN livro emprestado nao pode ser emprestado de novo", () -> s.emprestar(1, 2));
    }

    private static void testarDevolucaoSemEmprestimo() {
        Ambiente a = novoAmbienteBasico();
        esperarErro("RF04 devolver livro sem emprestimo aberto falha", () -> a.emDia(DIA_BASE).devolver(1));
    }

    private static void testarEntidadesInexistentes() {
        Ambiente a = novoAmbienteBasico();
        EmprestimoService s = a.emDia(DIA_BASE);
        esperarErro("RF03 livro inexistente e rejeitado", () -> s.emprestar(99, 1));
        esperarErro("RF03 usuario inexistente e rejeitado", () -> s.emprestar(1, 99));
    }

    // ---------------- utilitários de teste ----------------

    private static Ambiente novoAmbienteBasico() {
        Ambiente a = new Ambiente();
        a.catalogo.cadastrarLivro(1, "Clean Code", "Robert C. Martin");
        a.catalogo.cadastrarUsuario(1, "Ana (aluna)", "A");
        a.catalogo.cadastrarUsuario(2, "Carlos (professor)", "P");
        return a;
    }

    private static boolean igual(BigDecimal valor, String esperado) {
        return valor.compareTo(new BigDecimal(esperado)) == 0;
    }

    private static void verificar(String descricao, boolean condicao) {
        if (condicao) {
            ok++;
            System.out.println("[OK]    " + descricao);
        } else {
            falhas++;
            System.out.println("[FALHA] " + descricao);
        }
    }

    private static void esperarErro(String descricao, Runnable acao) {
        try {
            acao.run();
            verificar(descricao, false);
        } catch (RegraNegocioException e) {
            verificar(descricao + " (" + e.getMessage() + ")", true);
        }
    }
}
