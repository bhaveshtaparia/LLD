package strategy;

import enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeBasedFee implements FeeStrategy {

    public double getFee(LocalDateTime startTime, LocalDateTime endTime, VehicleType vehicleType){
        Duration duration = Duration.between(startTime,endTime);
        return vehicleType.getFee()*Math.ceil(duration.toMinutes()/60.0);
    }
}
