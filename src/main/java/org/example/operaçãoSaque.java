package org.example;

import java.math.BigDecimal;

public class operaçãoSaque implements Runnable {

    @Override
    public void run() {
        executar();
        System.out.println(Thread.currentThread().getName());
    }

    private conta conta;
    private BigDecimal valor;


    public operaçãoSaque(conta conta, BigDecimal valor) {
        this.conta = conta;
        this.valor = valor;
    }

    public synchronized void executar() {
        System.out.println("iniciando operação saque");
        var saldoAtual = conta.getSaldo();

        if (saldoAtual.compareTo(valor) >= 0) {
            System.out.println("debitando valor na conta");
            conta.debitarSaldo(valor);
            System.out.println("saldo atual: " + conta.getSaldo());
        }
        System.out.println("operação finalizada");
    }
}