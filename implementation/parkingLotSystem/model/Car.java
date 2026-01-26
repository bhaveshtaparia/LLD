package model;

import enums.VehicleType;

public class Car implements Vehicle{
    private  final String licensePlate;

    public Car(String licensePlate){
        this.licensePlate=licensePlate;
    }

    public String getLicensePlate(){
        return  licensePlate;
    }
    public VehicleType getType(){
        return VehicleType.CAR;
    }

}
