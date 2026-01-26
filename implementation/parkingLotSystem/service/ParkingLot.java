package service;

import model.Floor;
import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import strategy.FeeStrategy;
import strategy.PaymentStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private List<Floor>floors;
    private final FeeStrategy feeStrategy;
    private final PaymentStrategy paymentStrategy;
    private  static  ParkingLot parkingLot;

    private ParkingLot(FeeStrategy feeStrategy, PaymentStrategy paymentStrategy){
        this.feeStrategy=feeStrategy;
        this.paymentStrategy=paymentStrategy;
        this.floors= new ArrayList<>();
    }
    public static ParkingLot getInstance(FeeStrategy feeStrategy, PaymentStrategy paymentStrategy){
        if(parkingLot==null){
            synchronized (ParkingLot.class){
                if(parkingLot==null){
                    parkingLot= new ParkingLot(feeStrategy,paymentStrategy);
                }
            }
        }
        return parkingLot;
    }

    public void  addFloors(Floor f){
        floors.add(f);
    }

    public  Ticket  generateTicket(Vehicle v){
        for (Floor f:floors){
            ParkingSlot parkingSlot=f.park(v.getType());
            if(parkingSlot!=null){
                return new Ticket(f.getId(),parkingSlot.getId(),v.getType(),v.getLicensePlate());
            }
        }
        return null;
    }

    public void exitProcess(Ticket ticket){
        for(Floor f: floors){
            if(f.getId().equals(ticket.getFloorId())){
                f.unpark(ticket.getSlotId());
                paymentStrategy.pay(feeStrategy.getFee(ticket.getEventTime(), LocalDateTime.now(),ticket.getVehicleType()));
            }
        }
    }


}
