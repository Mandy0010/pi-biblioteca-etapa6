package com.biblioteca.repository;

import com.biblioteca.model.Livro;
import java.util.Optional;

public interface LivroRepository {
    void salvar(Livro livro);
    Optional<Livro> buscarPorId(int id);
}
