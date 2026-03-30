package com.elevator;

import java.util.List;

public class NearestElevatorStrategy implements ElevatorChoosingStrategy {
    @Override
    public ElevatorCar chooseElevator(List<ElevatorCar> elevators, ExternalRequest request) {
        ElevatorCar bestCar = null;
        int minDistance = Integer.MAX_VALUE;

        for (ElevatorCar car : elevators) {
            if (car.getState() == State.MAINTENANCE || car.isEmergency()) {
                continue;
            }

            int distance = Math.abs(car.getCurrentFloor() - request.getSourceFloor());
            if (distance < minDistance) {
                minDistance = distance;
                bestCar = car;
            }
        }
        return bestCar;
    }
}
