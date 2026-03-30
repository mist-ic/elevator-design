package com.elevator;

public class ControlButton extends Button {
    private final ControlType type;

    public ControlButton(ControlType type) {
        this.type = type;
    }

    public ControlType getType() {
        return type;
    }
}
