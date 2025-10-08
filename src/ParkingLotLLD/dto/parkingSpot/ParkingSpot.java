package ParkingLotLLD.dto.parkingSpot;

import ParkingLotLLD.dto.vehicle.Vehicle;
import ParkingLotLLD.dto.enums.SpotType;

public abstract class ParkingSpot {
    String spotID;
    SpotType spotType;
    Vehicle vehicle;
    boolean isAvailable;

    public ParkingSpot(String spotID, SpotType spotType) {
        this.spotID = spotID;
        this.spotType = spotType;
        this.isAvailable = true;
        this.vehicle = null;
    }

    public String getSpotID() {
        return spotID;
    }

    public void setSpotID(String spotID) {
        this.spotID = spotID;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public void setSpotType(SpotType spotType) {
        this.spotType = spotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
