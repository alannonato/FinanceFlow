package com.financeflow.clearing.domain.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Conta {
    private final Long id;
    private BigDecimal saldoFinanceiro;
    private final Map<String, Integer> custodiaAtivos; //Ativo -> Quantidade

    public Conta(Long id, BigDecimal saladoInicial, Map<String, Integer> custodiaInicial){
        this.id = id;
        this.saldoFinanceiro = saladoInicial;
        this.custodiaAtivos = new HashMap<>(custodiaInicial);
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getSaldoFinanceiro(){
        return  saldoFinanceiro;
    }

    public Map<String, Integer> getCustodiaAtivos(){
        return Collections.unmodifiableMap(custodiaAtivos);
    }

    public synchronized void creditar(BigDecimal valor){
        if(valor.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Valor deve ser positivo");
        this.saldoFinanceiro = this.saldoFinanceiro.add(valor);
    }

    public synchronized void debitar(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Valor deve ser positivo");
        if (this.saldoFinanceiro.compareTo(valor) < 0) {
            throw new com.financeflow.clearing.domain.exceptions.SaldoInsuficienteException("Conta " + id + " sem saldo.");
        }
        this.saldoFinanceiro = this.saldoFinanceiro.subtract(valor);
    }

    public synchronized void adicionarCustodia(String ativo, int quantidade){
        this.custodiaAtivos.put(ativo, this.custodiaAtivos.getOrDefault(ativo,0) + quantidade);
    }

    public synchronized void removerCustodia(String ativo, int quantidade){
        int atual = this.custodiaAtivos.getOrDefault(ativo,0);

        if(atual < quantidade){
            throw new com.financeflow.clearing.domain.exceptions.CustodiaInsuficienteException("Custódia insuficiente para o ativo " + ativo);
        }
        this.custodiaAtivos.put(ativo, atual - quantidade);
    }
}
