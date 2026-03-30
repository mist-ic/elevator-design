package com.elevator;

public class MovementManager {
    public void move(ElevatorCar car) {
        if (car.getDoor().isOpen()) {
            car.getDoor().close();
        }

        if (car.getSensorData().isOverweight()) {
            car.getSafetyManager().handleOverweight(car);
            return;
        }

        if (!car.getSafetyManager().canMove(car.getSensorData(), car.isEmergency())) {
            return;
        }

        Direction nextDirection = car.getQueueStrategy().getNextDirection(car);

        if (nextDirection == null) {
            car.setState(State.IDLE);
            return;
        }

        if (nextDirection == Direction.UP) {
            car.setState(State.UP);
            car.setCurrentFloor(car.getCurrentFloor() + 1);
        } else {
            car.setState(State.DOWN);
            car.setCurrentFloor(car.getCurrentFloor() - 1);
        }

        if (car.hasRequestAtCurrentFloor()) {
            System.out.println("elevator " + car.getId() + " reached floor " + car.getCurrentFloor());
            car.getDoor().open();
            car.removeCurrentFloorRequest();
        }
    }
}
