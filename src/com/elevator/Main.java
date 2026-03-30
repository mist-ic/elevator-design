package com.elevator;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SYSTEM SETUP BY ADMIN ===");

        ElevatorSystem system = new ElevatorSystem();
        AdminService admin = new AdminService(system);

        admin.addFloors(0, 10);
        admin.addElevators(3, 10);
        admin.updateStrategy(new NearestElevatorStrategy());

        System.out.println("=== SYSTEM READY ===\n");

        System.out.println("=== USER REQUESTS ===");
        
        System.out.println("-> user at floor 3 clicks UP panel");
        Floor floor3 = system.getFloors().get(3);
        floor3.getPanel().pressUp();

        System.out.println("-> user at floor 7 clicks DOWN panel");
        Floor floor7 = system.getFloors().get(7);
        floor7.getPanel().pressDown();

        System.out.println("-> user inside elevator 0 clicks floor 8 button");
        ElevatorCar elevatorZero = system.getElevators().get(0);
        elevatorZero.getPanel().pressFloorButton(elevatorZero, 8);

        // System.out.println("-> user presses emergency button");
        // elevatorZero.getPanel().pressEmergency(elevatorZero);

        simulate(system, 10);
    }

    private static void simulate(ElevatorSystem system, int steps) {
        System.out.println("\n=== SIMULATION START ===");
        
        for (int t = 1; t <= steps; t++) {
            System.out.println("\ntime step: " + t);

            for (ElevatorCar elevator : system.getElevators()) {
                elevator.move();
                System.out.println("elevator " + elevator.getId() + 
                                   " | floor: " + elevator.getCurrentFloor() + 
                                   " | state: " + elevator.getState() + 
                                   " | door: " + (elevator.getDoor().isOpen() ? "OPEN" : "CLOSED"));
            }
        }
        
        System.out.println("\n=== SIMULATION END ===");
    }
}
