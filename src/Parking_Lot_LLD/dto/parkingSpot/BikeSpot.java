package Parking_Lot_LLD.dto.parkingSpot;


import Parking_Lot_LLD.enums.SpotType;

public class BikeSpot extends ParkingSpot {
    public BikeSpot(String spotID) {
        super(spotID, SpotType.BIKE);
    }
}
