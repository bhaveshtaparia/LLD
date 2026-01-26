package model;

import enums.VehicleType;

import java.util.*;

public class Floor {
//    private List<ParkingSlot> slots;
    private Map<VehicleType, List<ParkingSlot>>availableSlot;
    private Map<String,ParkingSlot>occupiedSlot;
    private String id;

    public Floor(String id){
        this.id=id;
//        slots = new ArrayList<>();
        availableSlot= new HashMap<>();
        occupiedSlot = new HashMap<>();
    }

    public void  addSlots(ParkingSlot slot){
        if(availableSlot.containsKey(slot.getType())){
            availableSlot.get(slot.getType()).add(slot);
        }else {
            List<ParkingSlot>st = new ArrayList<>();
            st.add(slot);
            availableSlot.put(slot.getType(),st);
        }
//        slots.add(slot);
    }

    public String  getId(){
        return id;
    }

    public ParkingSlot park(VehicleType type){
        List<ParkingSlot> slots = availableSlot.get(type);
        for(ParkingSlot slot:slots){
            if(!slot.isOccupied()){
                if(slot.tryOccupy()){
                    return slot;
                }
            }
        }
        return null;
    }


    public void unpark(String slotId){
        ParkingSlot parkingSlot=occupiedSlot.get(slotId);
        parkingSlot.free();
        occupiedSlot.remove(slotId);
        availableSlot.get(parkingSlot.getType()).add(parkingSlot);

//        for(ParkingSlot p:slots) {
//            if (p.getId().equals(slotId)) {
//                p.free();
//                return;
//            }
//        }
    }

}
