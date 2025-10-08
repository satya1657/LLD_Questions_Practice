package Parking_Lot_LLD.dto.vehicle;


import Parking_Lot_LLD.enums.VehicleType;

public class Bike extends Vehicle{
    public Bike(String vehicleNumber) {
        super(vehicleNumber, VehicleType.BIKE);
    }
}
