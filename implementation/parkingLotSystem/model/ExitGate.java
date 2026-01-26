package model;

import service.ParkingLot;

public class ExitGate {

    public void exit(ParkingLot parkingLot, Ticket ticket){
        if(ticket==null){
            return;
        }
          parkingLot.exitProcess(ticket);
    }
}
