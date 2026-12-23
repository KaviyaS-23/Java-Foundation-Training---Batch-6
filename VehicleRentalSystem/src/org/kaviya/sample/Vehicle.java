package org.kaviya.sample;

public abstract class Vehicle{
    private String registrationNumber;
    private VehicleType vehicleType;

    public Vehicle(String registrationNumber,VehicleType vehicleType){
        if(registrationNumber==null || registrationNumber.isBlank()){
            throw new IllegalArgumentException("Invalid Registration Number");
        }
        this.registrationNumber=registrationNumber;
        this.vehicleType=vehicleType;
    }
    public String getRegistrationNumber(){
        return registrationNumber;
    }
    public VehicleType getVehicleType(){
        return vehicleType;
    }
    public double getDailyRate(){
        return vehicleType.getDailyRate();
    }
    public abstract double lateFee(int days);

}

// Car class
class Car extends Vehicle implements Insurable{
    private int seatingCapacity;

    public Car(String number,int seatingCapacity){
        super(number,VehicleType.CAR);
        this.seatingCapacity=seatingCapacity;
    }

    public int getSeatingCapacity(){
        return seatingCapacity;
    }

    @Override
    public double lateFee(int days){
        return days*500;
    }

    @Override
    public double calculateInsurance(){
        return 1500;
    }

}

// Bike class
class Bike extends Vehicle implements Insurable{
    private int engineCC;

    public Bike(String number,int engineCC){
        super(number,VehicleType.BIKE);
        this.engineCC=engineCC;
    }

    public int getEngineCC(){
        return engineCC;
    }

    @Override
    public double lateFee(int days){
        return days*200;
    }

    @Override
    public double calculateInsurance(){
        return 500;
    }

}

// Van class
class Van extends Vehicle{
    private double loadCapacity;

    public Van(String number,double loadCapacity){
        super(number,VehicleType.VAN);
        this.loadCapacity=loadCapacity;
    }

    public double getLoadCapacity(){
        return loadCapacity;
    }

    @Override
    public double lateFee(int days){
        return days*800;
    }
}
