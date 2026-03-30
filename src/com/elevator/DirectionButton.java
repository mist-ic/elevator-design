package com.elevator;

public class DirectionButton extends Button {
    private final Direction direction;

    public DirectionButton(Direction direction) {
        this.direction = direction;
    }

    public Direction getDirection() {
        return direction;
    }
}
