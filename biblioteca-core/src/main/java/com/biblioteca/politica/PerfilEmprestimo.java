package com.biblioteca.politica;

/** Regras de empréstimo que variam conforme o tipo de usuário. */
public interface PerfilEmprestimo {
    String getNome();
    int getLimiteEmprestimos();
    int getPrazoDias();
    CalculadoraMulta getCalculadoraMulta();
}
