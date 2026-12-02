package com.biblioteca.service;

import com.biblioteca.exception.RegraNegocioException;
import com.biblioteca.model.Emprestimo;
import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.EmprestimoRepository;
import com.biblioteca.repository.LivroRepository;
import com.biblioteca.repository.UsuarioRepository;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;

/** Casos de uso de empréstimo e devolução (RF03 e RF04). */
public class EmprestimoService {
    private final LivroRepository livros;
    private final UsuarioRepository usuarios;
    private final EmprestimoRepository emprestimos;
    private final Clock relogio;

    public EmprestimoService(LivroRepository livros, UsuarioRepository usuarios,
                             EmprestimoRepository emprestimos, Clock relogio) {
        this.livros = livros;
        this.usuarios = usuarios;
        this.emprestimos = emprestimos;
        this.relogio = relogio;
    }

    public Emprestimo emprestar(int idLivro, int idUsuario) {
        Livro livro = buscarLivro(idLivro);
        Usuario usuario = buscarUsuario(idUsuario);
        validarLimite(usuario);

        livro.marcarComoEmprestado();
        Emprestimo emprestimo = new Emprestimo(emprestimos.proximoId(), livro, usuario, LocalDate.now(relogio));
        emprestimos.salvar(emprestimo);
        return emprestimo;
    }

    public Emprestimo devolver(int idLivro) {
        Emprestimo emprestimo = emprestimos.buscarAbertoPorLivro(idLivro)
                .orElseThrow(() -> new RegraNegocioException("Emprestimo nao encontrado para o livro " + idLivro));

        LocalDate hoje = LocalDate.now(relogio);
        BigDecimal multa = emprestimo.getUsuario().getPerfil()
                .getCalculadoraMulta()
                .calcular(emprestimo.diasDeAtraso(hoje));

        emprestimo.encerrar(hoje, multa);
        emprestimo.getLivro().marcarComoDisponivel();
        emprestimos.salvar(emprestimo);
        return emprestimo;
    }

    private Livro buscarLivro(int id) {
        return livros.buscarPorId(id)
                .orElseThrow(() -> new RegraNegocioException("Livro nao existe: " + id));
    }

    private Usuario buscarUsuario(int id) {
        return usuarios.buscarPorId(id)
                .orElseThrow(() -> new RegraNegocioException("Usuario nao existe: " + id));
    }

    private void validarLimite(Usuario usuario) {
        long abertos = emprestimos.contarAbertosDoUsuario(usuario.getId());
        if (abertos >= usuario.getPerfil().getLimiteEmprestimos()) {
            throw new RegraNegocioException("Limite de emprestimos atingido");
        }
    }
}
