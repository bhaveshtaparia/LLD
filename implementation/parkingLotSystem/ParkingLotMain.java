import enums.VehicleType;
import factory.VehicleFactory;
import model.*;
import service.ParkingLot;
import strategy.TimeBasedFee;
import strategy.UpiPayment;

public class ParkingLotMain {

    public static void main(String []args){

        TimeBasedFee timeBasedFee = new TimeBasedFee();
        UpiPayment upiPayment = new UpiPayment();
        ParkingLot parkingLot = ParkingLot.getInstance(timeBasedFee,upiPayment);
        Floor f1 = new Floor("1");
        Floor f2 = new Floor("2");
        Floor f3 = new Floor("3");

        f1.addSlots(new ParkingSlot("a",VehicleType.BIKE));
        f1.addSlots(new ParkingSlot("b",VehicleType.CAR));
        f1.addSlots(new ParkingSlot("c",VehicleType.TRUCK));

        f2.addSlots(new ParkingSlot("a",VehicleType.BIKE));
//        f2.addSlots(new ParkingSlot("b",VehicleType.CAR));
        f2.addSlots(new ParkingSlot("c",VehicleType.TRUCK));

        parkingLot.addFloors(f1);
        parkingLot.addFloors(f2);

        Vehicle car1 = VehicleFactory.createVehicle(VehicleType.CAR,"1");
        Vehicle car2 = VehicleFactory.createVehicle(VehicleType.CAR,"2");
        Vehicle car3 = VehicleFactory.createVehicle(VehicleType.CAR,"3");

        EntryGate entryGate = new EntryGate();
        ExitGate exitGate = new ExitGate();

        Ticket ticket = entryGate.getTicket(parkingLot,car1);
//        Thread t1 = new Thread(()->entryGate.getTicket(parkingLot,car2));
//        Thread t2 = new Thread(()->entryGate.getTicket(parkingLot,car3));
//        Thread t3 = new Thread(()->entryGate.getTicket(parkingLot,car1));
        Ticket ticket2 = entryGate.getTicket(parkingLot,car2);
        Ticket ticket3 = entryGate.getTicket(parkingLot,car3);
//        t1.start();
//        t2.start();
//        t3.start();
        exitGate.exit(parkingLot,ticket);

    }
}
