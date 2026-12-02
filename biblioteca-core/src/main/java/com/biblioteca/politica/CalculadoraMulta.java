package com.biblioteca.politica;

import java.math.BigDecimal;

/** Estratégia de cálculo de multa por atraso. */
public interface CalculadoraMulta {
    BigDecimal calcular(long diasAtraso);
}
