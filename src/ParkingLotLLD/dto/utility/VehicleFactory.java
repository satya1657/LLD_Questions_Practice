package ParkingLotLLD.dto.utility;

import ParkingLotLLD.dto.vehicle.*;

public class VehicleFactory {
    public Vehicle getVehicle(String vehicle, String vehicleNumber){
        switch (vehicle) {
            case "BUS":
                return new Bus(vehicleNumber);
            case "CAR":
                return new Car(vehicleNumber);
            case "BIKE":
                return new Bike(vehicleNumber);
            case "TRUCK":
                return new Truck(vehicleNumber);
            default:
                return null;
        }
    }
}
