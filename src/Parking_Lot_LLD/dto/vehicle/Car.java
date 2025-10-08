package Parking_Lot_LLD.dto.vehicle;


import Parking_Lot_LLD.enums.VehicleType;

public class Car extends Vehicle{
    public Car(String vehicleNumber) {
        super(vehicleNumber, VehicleType.CAR);
    }
}
