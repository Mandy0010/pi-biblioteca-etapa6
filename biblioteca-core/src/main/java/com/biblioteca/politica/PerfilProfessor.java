package com.biblioteca.politica;

import java.math.BigDecimal;

public class PerfilProfessor implements PerfilEmprestimo {
    private final CalculadoraMulta multa =
            new MultaComTeto(new MultaDiaria(new BigDecimal("0.50")), new BigDecimal("10.00"));

    @Override public String getNome() { return "PROFESSOR"; }
    @Override public int getLimiteEmprestimos() { return 5; }
    @Override public int getPrazoDias() { return 15; }
    @Override public CalculadoraMulta getCalculadoraMulta() { return multa; }
}
