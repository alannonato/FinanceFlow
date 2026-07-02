package com.financeflow.clearing.domain.model;

import java.math.BigDecimal;

public class Transacao {
    private final String idCorrelation;
    private final Long idClienteOrigem;
    private final Long idClienteDestino;
    private final BigDecimal valor;
    private final String ativo;
    private final int quantidade;

    public Transacao(String idCorrelation, Long idClienteOrigem, Long idClienteDestino, BigDecimal valor, String ativo, int quantidade) {
        this.idCorrelation = idCorrelation;
        this.idClienteOrigem = idClienteOrigem;
        this.idClienteDestino = idClienteDestino;
        this.valor = valor;
        this.ativo = ativo;
        this.quantidade = quantidade;
    }

    public abstract void executarLiquidador(Conta origem, Conta Destino);
    public abstract BigDecimal calcularTaxas();

    public String getIdCorrelation() {
        return idCorrelation;
    }

    public Long getIdClienteOrigem() {
        return idClienteOrigem;
    }

    public Long getIdClienteDestino() {
        return idClienteDestino;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public String getAtivo() {
        return ativo;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
