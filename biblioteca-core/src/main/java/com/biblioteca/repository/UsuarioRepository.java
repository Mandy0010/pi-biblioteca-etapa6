package com.biblioteca.repository;

import com.biblioteca.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository {
    void salvar(Usuario usuario);
    Optional<Usuario> buscarPorId(int id);
}
