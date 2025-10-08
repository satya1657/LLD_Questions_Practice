package ParkingLotLLD.dto.vehicle;

import ParkingLotLLD.dto.enums.VehicleType;

public class Truck extends Vehicle{
    public Truck(String vehicleNumber) {
        super(vehicleNumber, VehicleType.TRUCK);
    }
}
