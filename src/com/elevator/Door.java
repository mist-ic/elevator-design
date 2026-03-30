package com.elevator;

public class Door {
    private boolean open;

    public void open() {
        open = true;
        System.out.println("door opened");
    }

    public void close() {
        open = false;
        System.out.println("door closed");
    }

    public boolean isOpen() {
        return open;
    }
}
