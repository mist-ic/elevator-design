package com.elevator;

public class DirectionalQueueStrategy implements QueueProcessingStrategy {
    @Override
    public Direction getNextDirection(ElevatorCar car) {
        if (car.getState() == State.UP && !car.getUpRequests().isEmpty()) {
            return Direction.UP;
        }
        if (car.getState() == State.DOWN && !car.getDownRequests().isEmpty()) {
            return Direction.DOWN;
        }

        if (!car.getUpRequests().isEmpty()) {
            return Direction.UP;
        }
        if (!car.getDownRequests().isEmpty()) {
            return Direction.DOWN;
        }

        return null;
    }
}
