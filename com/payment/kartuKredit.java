package com.payment;

public class kartuKredit implements payment {

    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Pembayaran via Kartu Kredit sebesar " + nominal);
    }

    @Override
    public void cetakStruk() {
        System.out.println("Struk Kartu Kredit");
    }
}