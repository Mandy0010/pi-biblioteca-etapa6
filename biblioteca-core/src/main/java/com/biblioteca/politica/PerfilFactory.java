package com.biblioteca.politica;

import com.biblioteca.exception.RegraNegocioException;

/** Fábrica simples: converte o código do tipo de usuário no perfil correspondente. */
public final class PerfilFactory {
    private PerfilFactory() { }

    public static PerfilEmprestimo criar(String tipo) {
        if (tipo == null) {
            throw new RegraNegocioException("Tipo de usuario invalido");
        }
        switch (tipo.trim().toUpperCase()) {
            case "A":
            case "ALUNO":
                return new PerfilAluno();
            case "P":
            case "PROFESSOR":
                return new PerfilProfessor();
            default:
                throw new RegraNegocioException("Tipo de usuario invalido: " + tipo);
        }
    }
}
