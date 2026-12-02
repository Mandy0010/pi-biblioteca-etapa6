package com.biblioteca.politica;

import java.math.BigDecimal;

/** Decorator: limita o valor calculado por outra calculadora a um teto. */
public class MultaComTeto implements CalculadoraMulta {
    private final CalculadoraMulta base;
    private final BigDecimal teto;

    public MultaComTeto(CalculadoraMulta base, BigDecimal teto) {
        this.base = base;
        this.teto = teto;
    }

    @Override
    public BigDecimal calcular(long diasAtraso) {
        return base.calcular(diasAtraso).min(teto).setScale(2);
    }
}
