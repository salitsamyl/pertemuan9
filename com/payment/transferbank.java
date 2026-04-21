package com.payment;

public class transferbank implements payment {

    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Pembayaran via Transfer Bank sebesar " + nominal);
    }

    @Override
    public void cetakStruk() {
        System.out.println("Struk Transfer Bank");
    }
}