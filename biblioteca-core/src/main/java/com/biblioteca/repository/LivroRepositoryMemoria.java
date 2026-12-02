package com.biblioteca.repository;

import com.biblioteca.model.Livro;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LivroRepositoryMemoria implements LivroRepository {
    private final Map<Integer, Livro> dados = new HashMap<>();

    @Override public void salvar(Livro livro) { dados.put(livro.getId(), livro); }
    @Override public Optional<Livro> buscarPorId(int id) { return Optional.ofNullable(dados.get(id)); }
}
