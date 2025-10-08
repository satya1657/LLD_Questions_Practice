package ParkingLotLLD.dto.vehicle;

import ParkingLotLLD.dto.enums.VehicleType;

public class Bus extends Vehicle{
    public Bus(String vehicleNumber) {
        super(vehicleNumber, VehicleType.BUS);
    }
}
