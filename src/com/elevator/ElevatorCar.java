package com.elevator;

import java.util.PriorityQueue;

public class ElevatorCar {
    private final int id;
    private int currentFloor;
    private State state;
    private boolean emergency;

    private final Door door;
    private final SensorData sensorData;
    private final SafetyManager safetyManager;
    private final MovementManager movementManager;
    private final QueueProcessingStrategy queueStrategy;
    private final InternalPanel panel;

    private final PriorityQueue<Integer> upRequests;
    private final PriorityQueue<Integer> downRequests;

    public ElevatorCar(int id, int maxFloor) {
        this.id = id;
        this.currentFloor = 0;
        this.state = State.IDLE;
        
        this.door = new Door();
        this.sensorData = new SensorData();
        this.safetyManager = new SafetyManager();
        this.movementManager = new MovementManager();
        this.queueStrategy = new DirectionalQueueStrategy();
        this.panel = new InternalPanel(maxFloor);

        this.upRequests = new PriorityQueue<>();
        this.downRequests = new PriorityQueue<>((a, b) -> b - a);
    }

    public void addRequest(int floor, Direction direction) {
        if (direction == Direction.UP) {
            upRequests.add(floor);
        } else {
            downRequests.add(floor);
        }
    }

    public void removeCurrentFloorRequest() {
        upRequests.remove(currentFloor);
        downRequests.remove(currentFloor);
    }

    public boolean hasRequestAtCurrentFloor() {
        return upRequests.contains(currentFloor) || downRequests.contains(currentFloor);
    }

    public void move() {
        movementManager.move(this);
    }

    public int getId() { return id; }
    public int getCurrentFloor() { return currentFloor; }
    public void setCurrentFloor(int currentFloor) { this.currentFloor = currentFloor; }
    
    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    
    public boolean isEmergency() { return emergency; }
    public void setEmergency(boolean emergency) { this.emergency = emergency; }
    
    public Door getDoor() { return door; }
    public InternalPanel getPanel() { return panel; }
    public SensorData getSensorData() { return sensorData; }
    public SafetyManager getSafetyManager() { return safetyManager; }
    public QueueProcessingStrategy getQueueStrategy() { return queueStrategy; }
    
    public PriorityQueue<Integer> getUpRequests() { return upRequests; }
    public PriorityQueue<Integer> getDownRequests() { return downRequests; }
}
