package com.biblioteca.exception;

/** Violação de uma regra de negócio (dados inválidos, limite excedido, etc.). */
public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
