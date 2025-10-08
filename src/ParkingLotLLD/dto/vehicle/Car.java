package ParkingLotLLD.dto.vehicle;

import ParkingLotLLD.dto.enums.VehicleType;

public class Car extends Vehicle{
    public Car(String vehicleNumber) {
        super(vehicleNumber, VehicleType.CAR);
    }
}
