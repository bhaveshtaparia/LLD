package factory;

import enums.VehicleType;
import model.Bike;
import model.Car;
import model.Vehicle;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType type , String number){
        return switch (type) {
            case CAR -> new Car(number);
            case BIKE -> new Bike(number);
            default -> throw new IllegalArgumentException("unsupported vehicle type");
        };
    }
}
