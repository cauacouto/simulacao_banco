package org.example;

import java.math.BigDecimal;

public class conta {

    private cliente cliente;
    private BigDecimal saldo;


    public conta(cliente cliente, BigDecimal saldoInicial) {
        this.cliente = cliente;
        this.saldo = saldoInicial;
    }

    public  BigDecimal getSaldo() {
        return saldo;
    }

    public  void debitarSaldo(BigDecimal valor) {
        this.saldo = this.saldo.subtract(valor);
    }
}
