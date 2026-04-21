package com.payment;

public class eWallet implements payment {

    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Pembayaran via E-Wallet sebesar " + nominal);
    }

    @Override
    public void cetakStruk() {
        System.out.println("Struk E-Wallet");
    }
}