package com.biblioteca.repository;

import com.biblioteca.model.Emprestimo;
import java.util.Optional;

public interface EmprestimoRepository {
    int proximoId();
    void salvar(Emprestimo emprestimo);
    long contarAbertosDoUsuario(int idUsuario);
    Optional<Emprestimo> buscarAbertoPorLivro(int idLivro);
}
