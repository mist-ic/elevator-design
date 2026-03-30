package com.elevator;

public class ExternalRequest extends Request {
    private final Direction direction;

    public ExternalRequest(int sourceFloor, Direction direction) {
        super(sourceFloor);
        this.direction = direction;
    }

    public Direction getDirection() {
        return direction;
    }
}
