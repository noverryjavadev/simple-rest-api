package com.untuk.eksepsion.dto;

public class Counter {

    private Long value = 0L;

    public Long getValue() {
        return value;
    }

    public synchronized void increment(){
        value++;
    }
}
