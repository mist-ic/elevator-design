package com.elevator;

public abstract class Button {
    protected boolean pressed;

    public void press() {
        this.pressed = true;
    }

    public void reset() {
        this.pressed = false;
    }

    public boolean isPressed() {
        return pressed;
    }
}
