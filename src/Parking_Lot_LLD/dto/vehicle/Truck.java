package Parking_Lot_LLD.dto.vehicle;


import Parking_Lot_LLD.enums.VehicleType;

public class Truck extends Vehicle{
    public Truck(String vehicleNumber) {
        super(vehicleNumber, VehicleType.TRUCK);
    }
}
