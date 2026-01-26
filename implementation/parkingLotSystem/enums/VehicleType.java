package enums;

public enum VehicleType {
    CAR(20),BIKE(10),TRUCK(30);

    final double feeValue;
    private VehicleType(int feeValue){
        this.feeValue=feeValue;
    }
    public double getFee(){
        return this.feeValue;
    }
}
