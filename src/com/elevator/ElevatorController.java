package com.elevator;

import java.util.List;

public class ElevatorController {
    private final ElevatorChoosingStrategy strategy;

    public ElevatorController(ElevatorChoosingStrategy strategy) {
        this.strategy = strategy;
    }

    public void handleExternalRequest(List<ElevatorCar> elevators, ExternalRequest request) {
        ElevatorCar chosenCar = strategy.chooseElevator(elevators, request);
        if (chosenCar != null) {
            chosenCar.addRequest(request.getSourceFloor(), request.getDirection());
        }
    }

    public void handleInternalRequest(ElevatorCar elevator, InternalRequest request) {
        Direction direction = (request.getDestinationFloor() > elevator.getCurrentFloor()) 
            ? Direction.UP : Direction.DOWN;
        elevator.addRequest(request.getDestinationFloor(), direction);
    }
}
