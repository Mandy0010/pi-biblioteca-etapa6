package com.biblioteca.politica;

import java.math.BigDecimal;

public class PerfilAluno implements PerfilEmprestimo {
    private final CalculadoraMulta multa =
            new MultaComTeto(new MultaDiaria(new BigDecimal("1.00")), new BigDecimal("20.00"));

    @Override public String getNome() { return "ALUNO"; }
    @Override public int getLimiteEmprestimos() { return 3; }
    @Override public int getPrazoDias() { return 7; }
    @Override public CalculadoraMulta getCalculadoraMulta() { return multa; }
}
