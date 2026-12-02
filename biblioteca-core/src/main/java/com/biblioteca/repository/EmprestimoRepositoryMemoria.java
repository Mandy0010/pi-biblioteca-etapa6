package com.biblioteca.repository;

import com.biblioteca.model.Emprestimo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmprestimoRepositoryMemoria implements EmprestimoRepository {
    private final List<Emprestimo> dados = new ArrayList<>();
    private int contador = 0;

    @Override public int proximoId() { return ++contador; }

    @Override public void salvar(Emprestimo emprestimo) {
        if (!dados.contains(emprestimo)) {
            dados.add(emprestimo);
        }
    }

    @Override public long contarAbertosDoUsuario(int idUsuario) {
        return dados.stream()
                .filter(e -> e.isAberto() && e.getUsuario().getId() == idUsuario)
                .count();
    }

    @Override public Optional<Emprestimo> buscarAbertoPorLivro(int idLivro) {
        return dados.stream()
                .filter(e -> e.isAberto() && e.getLivro().getId() == idLivro)
                .findFirst();
    }
}
