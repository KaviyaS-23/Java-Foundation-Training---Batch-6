package org.kaviya.sample;

public enum VehicleType{
    CAR(2000),
    BIKE(800),
    VAN(3000);

    private double dailyRate;

    VehicleType(double dailyRate){
        this.dailyRate=dailyRate;
    }

    public double getDailyRate(){
        return dailyRate;
    }
}