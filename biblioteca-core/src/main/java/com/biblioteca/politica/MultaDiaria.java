package com.biblioteca.politica;

import java.math.BigDecimal;

/** Multa simples: valor fixo por dia de atraso. */
public class MultaDiaria implements CalculadoraMulta {
    private final BigDecimal valorPorDia;

    public MultaDiaria(BigDecimal valorPorDia) {
        this.valorPorDia = valorPorDia;
    }

    @Override
    public BigDecimal calcular(long diasAtraso) {
        if (diasAtraso <= 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        return valorPorDia.multiply(BigDecimal.valueOf(diasAtraso)).setScale(2);
    }
}
