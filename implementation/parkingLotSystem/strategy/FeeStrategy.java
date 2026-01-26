package strategy;

import enums.VehicleType;

import java.time.LocalDateTime;

public interface FeeStrategy {
    public double getFee(LocalDateTime startTime, LocalDateTime endTime, VehicleType vehicleType);
}
