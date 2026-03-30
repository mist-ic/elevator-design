package com.elevator;

public class EmergencyAlarm extends Alarm {
    @Override
    public void sound() {
        System.out.println("BEEP! EMERGENCY ALARM!");
    }
}
