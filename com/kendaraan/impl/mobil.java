package com.kendaraan.impl;

import com.kendaraan.kendaraan;

public class mobil implements kendaraan {

    @Override
    public void nyalakanMesin() {
        System.out.println("Mesin mobil dinyalakan");
    }

    @Override
    public void matikanMesin() {
        System.out.println("Mesin mobil dimatikan");
    }

    @Override
    public void jalan() {
        System.out.println("Mobil sedang berjalan");
    }
}