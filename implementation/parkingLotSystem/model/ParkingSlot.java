package model;

import enums.VehicleType;

import java.util.concurrent.atomic.AtomicBoolean;

public class ParkingSlot {
    private final AtomicBoolean occupied = new AtomicBoolean(false);
    private final VehicleType type;
    private final String id;

    public  ParkingSlot(String id, VehicleType type){
        this.id=id;
        this.type=type;
    }

    public boolean isOccupied(){
        return occupied.get();
    }

    public boolean tryOccupy(){
        return occupied.compareAndSet(false,true);
    }

    public void free(){
        occupied.set(false);
    }

    public VehicleType getType(){
        return type;
    }

    public String getId(){
        return id;
    }
}
