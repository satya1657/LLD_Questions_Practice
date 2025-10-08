package ParkingLotLLD.dto.parkingSpot;

import ParkingLotLLD.dto.enums.SpotType;

public class BikeSpot extends ParkingSpot {
    public BikeSpot(String spotID) {
        super(spotID, SpotType.BIKE);
    }
}
