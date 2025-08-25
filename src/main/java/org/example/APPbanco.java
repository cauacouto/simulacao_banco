package org.example;

import java.math.BigDecimal;

public class APPbanco {
    public static void main(String[] args) {
        cliente cliente = new cliente("joão");
        conta conta = new conta(cliente, new BigDecimal("150"));

       var operação = new operaçãoSaque(conta, new BigDecimal("150" ));


        Thread saqueJoao = new Thread(operação);
        Thread saqueMaria = new Thread(operação);


        saqueJoao.start();
        saqueMaria.start();


        System.out.println(Thread.currentThread().getName());

    }
}