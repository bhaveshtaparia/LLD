package model;

import service.ParkingLot;

public class EntryGate {

    public Ticket getTicket(ParkingLot parkingLot, Vehicle vehicle){
        System.out.println("getting ticket");
        Ticket ticket=parkingLot.generateTicket(vehicle);
        if(ticket==null) {
            System.out.println("parking lot is full sir, no place is empty");
        }
        else {
            System.out.println(ticket.toString());
        }
        return ticket;
    }
}
