package ParkingLotLLD.dto.vehicle;

import ParkingLotLLD.dto.enums.VehicleType;

public class Bike extends Vehicle{
    public Bike(String vehicleNumber) {
        super(vehicleNumber, VehicleType.BIKE);
    }
}
