package com.biblioteca.service;

import com.biblioteca.exception.RegraNegocioException;
import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import com.biblioteca.politica.PerfilFactory;
import com.biblioteca.repository.LivroRepository;
import com.biblioteca.repository.UsuarioRepository;

/** Cadastro de livros e usuários (RF01 e RF02). */
public class CatalogoService {
    private final LivroRepository livros;
    private final UsuarioRepository usuarios;

    public CatalogoService(LivroRepository livros, UsuarioRepository usuarios) {
        this.livros = livros;
        this.usuarios = usuarios;
    }

    public Livro cadastrarLivro(int id, String titulo, String autor) {
        exigirTexto(titulo, "Titulo");
        exigirTexto(autor, "Autor");
        Livro livro = new Livro(id, titulo.trim(), autor.trim());
        livros.salvar(livro);
        return livro;
    }

    public Usuario cadastrarUsuario(int id, String nome, String tipo) {
        exigirTexto(nome, "Nome");
        Usuario usuario = new Usuario(id, nome.trim(), PerfilFactory.criar(tipo));
        usuarios.salvar(usuario);
        return usuario;
    }

    private void exigirTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new RegraNegocioException(campo + " e obrigatorio");
        }
    }
}
