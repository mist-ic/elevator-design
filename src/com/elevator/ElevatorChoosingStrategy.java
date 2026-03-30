package com.elevator;

import java.util.List;

public interface ElevatorChoosingStrategy {
    ElevatorCar chooseElevator(List<ElevatorCar> elevators, ExternalRequest request);
}
