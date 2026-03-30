package com.elevator;

public class OverweightAlarm extends Alarm {
    @Override
    public void sound() {
        System.out.println("BEEP! OVERWEIGHT ALARM!");
    }
}
