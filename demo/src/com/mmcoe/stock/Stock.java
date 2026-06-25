package com.mmcoe.stock;

public class Stock implements Holder, Exchanage {

    @Override
    public void viewQuote() {
        System.out.println("view Quote");
    }

    @Override
    public void getQuote() {
        System.out.println("Get Quote");
    }

    @Override
    public void setQuote() {
        System.out.println("Set Quote");
    }
}