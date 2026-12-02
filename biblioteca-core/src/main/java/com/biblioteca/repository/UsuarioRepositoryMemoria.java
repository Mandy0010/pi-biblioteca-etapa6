package com.biblioteca.repository;

import com.biblioteca.model.Usuario;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UsuarioRepositoryMemoria implements UsuarioRepository {
    private final Map<Integer, Usuario> dados = new HashMap<>();

    @Override public void salvar(Usuario usuario) { dados.put(usuario.getId(), usuario); }
    @Override public Optional<Usuario> buscarPorId(int id) { return Optional.ofNullable(dados.get(id)); }
}
