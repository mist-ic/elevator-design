package com.elevator;

public class FloorButton extends Button {
    private final int floor;

    public FloorButton(int floor) {
        this.floor = floor;
    }

    public int getFloor() {
        return floor;
    }
}
