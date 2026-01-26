package model;

import enums.VehicleType;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private  final String floorId;
    private  final  String slotId;
    private  final VehicleType vehicleType;
    private final LocalDateTime eventTime;
    private final  String id;
    private final  String licenseNumber;

    public Ticket(String floorId, String slotId, VehicleType vehicleType, String licenseNumber){
        this.floorId=floorId;
        this.slotId=slotId;
        this.vehicleType=vehicleType;


//        this.eventTime=LocalDateTime.now()
        //for testing only
        this.eventTime=LocalDateTime.now().minusHours(1).minusMinutes(1);
        this.id= UUID.randomUUID().toString();
        this.licenseNumber=licenseNumber;
    }

    @Override
    public String toString() {
        return this.getEventTime()+"\n Floor id "+this.getFloorId()+"\n Slot id "+ this.getSlotId()+ "\n vehicle Type " +this.getVehicleType()+
                "\n License Number"+this.getLicenseNumber()+"\n id "+this.getId();
    }

    public String getFloorId(){
        return  floorId;
    }

    public String getSlotId(){
        return  slotId;
    }

    public String getLicenseNumber(){
        return  licenseNumber;
    }

    public String getId(){
        return  id;
    }

    public LocalDateTime getEventTime(){
        return  eventTime;
    }

    public VehicleType getVehicleType(){
        return vehicleType;
    }
}
