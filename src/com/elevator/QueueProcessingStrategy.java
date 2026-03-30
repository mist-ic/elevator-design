package com.elevator;

public interface QueueProcessingStrategy {
    Direction getNextDirection(ElevatorCar car);
}
