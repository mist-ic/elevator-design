package com.elevator;

public class SafetyManager {
    private final Alarm overweightAlarm = new OverweightAlarm();
    private final Alarm emergencyAlarm = new EmergencyAlarm();

    public boolean canMove(SensorData sensorData, boolean isEmergency) {
        return !sensorData.isOverweight() && !isEmergency;
    }

    public void handleEmergency(ElevatorCar car) {
        car.setEmergency(true);
        emergencyAlarm.sound();
        car.getDoor().open();
    }

    public void handleOverweight(ElevatorCar car) {
        overweightAlarm.sound();
        car.getDoor().open();
    }
}
