package com.kendaraan.impl;

import com.kendaraan.kendaraan;

public class motor implements kendaraan {

    @Override
    public void nyalakanMesin() {
        System.out.println("Mesin motor dinyalakan");
    }

    @Override
    public void matikanMesin() {
        System.out.println("Mesin motor dimatikan");
    }

    @Override
    public void jalan() {
        System.out.println("Motor sedang berjalan");
    }
}