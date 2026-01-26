package model;

import enums.VehicleType;

public class Bike implements Vehicle{
    private  final String licensePlate;

    public Bike(String licensePlate){
        this.licensePlate=licensePlate;
    }

    public String getLicensePlate(){
        return  licensePlate;
    }

    public VehicleType getType(){
        return VehicleType.BIKE;
    }
}
