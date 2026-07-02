package com.financeflow.clearing.domain.exceptions;

public class CustodiaInsuficienteException extends RuntimeException {
    public CustodiaInsuficienteException(String message) {
        super(message);
    }
}
