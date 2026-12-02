package com.biblioteca.model;

import com.biblioteca.exception.RegraNegocioException;

public class Livro {
    private final int id;
    private final String titulo;
    private final String autor;
    private boolean disponivel = true;

    public Livro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }

    public void marcarComoEmprestado() {
        if (!disponivel) {
            throw new RegraNegocioException("Livro indisponivel");
        }
        disponivel = false;
    }

    public void marcarComoDisponivel() {
        disponivel = true;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }
}
