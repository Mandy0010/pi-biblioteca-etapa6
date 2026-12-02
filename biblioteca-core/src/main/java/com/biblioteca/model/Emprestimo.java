package com.biblioteca.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private final int id;
    private final Livro livro;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private BigDecimal multa = BigDecimal.ZERO.setScale(2);

    public Emprestimo(int id, Livro livro, Usuario usuario, LocalDate dataEmprestimo) {
        this.id = id;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(usuario.getPerfil().getPrazoDias());
    }

    public boolean isAberto() {
        return dataDevolucao == null;
    }

    public long diasDeAtraso(LocalDate dataReferencia) {
        return Math.max(0, ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataReferencia));
    }

    public void encerrar(LocalDate data, BigDecimal multaCalculada) {
        this.dataDevolucao = data;
        this.multa = multaCalculada;
    }

    public int getId() { return id; }
    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public BigDecimal getMulta() { return multa; }
}
