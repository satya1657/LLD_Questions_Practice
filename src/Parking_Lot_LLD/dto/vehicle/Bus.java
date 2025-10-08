package Parking_Lot_LLD.dto.vehicle;


import Parking_Lot_LLD.enums.VehicleType;

public class Bus extends Vehicle{
    public Bus(String vehicleNumber) {
        super(vehicleNumber, VehicleType.BUS);
    }
}
