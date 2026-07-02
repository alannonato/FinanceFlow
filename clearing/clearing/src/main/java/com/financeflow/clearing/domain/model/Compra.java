package com.financeflow.clearing.domain.model;

import java.math.BigDecimal;

public class Compra extends  Transacao{
    public Compra(String idCorrelation, Long idClienteOrigem, Long idClienteDestino, BigDecimal valor, String ativo, int quantidade) {
        super(idCorrelation, idClienteOrigem, idClienteDestino, valor, ativo, quantidade);
    }

    @Override
    public void executarLiquidador(Conta comprador, Conta vendedor){
        BigDecimal custoTotal = getValor().add(calcularTaxas());
        comprador.debitar(custoTotal);
        vendedor.creditar(getValor());
        comprador.adicionarCustodia(getAtivo(),getQuantidade());
        vendedor.removerCustodia(getAtivo(),getQuantidade());
    }

    @Override
    public BigDecimal calcularTaxas(){
        //Taxa de liquidação ficticia.
        return getValor().multiply(new BigDecimal("0.00027"));
    }
}
