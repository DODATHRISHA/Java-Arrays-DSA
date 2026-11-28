package com.oops.Abstract;

public class PaymentResult {

    public static void main(String[] args) {

        Payment p;

        p = new UpiPayment();
        p.makePayment();

        p = new CreaditPayment();
        p.makePayment();

        p = new NetBanking();
        p.makePayment();
    }
}
