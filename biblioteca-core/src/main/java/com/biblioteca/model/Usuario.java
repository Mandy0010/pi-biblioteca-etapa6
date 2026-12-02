package com.biblioteca.model;

import com.biblioteca.politica.PerfilEmprestimo;

public class Usuario {
    private final int id;
    private final String nome;
    private final PerfilEmprestimo perfil;

    public Usuario(int id, String nome, PerfilEmprestimo perfil) {
        this.id = id;
        this.nome = nome;
        this.perfil = perfil;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public PerfilEmprestimo getPerfil() { return perfil; }
}
