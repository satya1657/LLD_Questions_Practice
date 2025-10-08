package ParkingLotLLD.dto.parkingSpot;

import ParkingLotLLD.dto.enums.SpotType;

public class TruckSpot extends ParkingSpot {
    public TruckSpot(String spotID) {
        super(spotID, SpotType.TRUCK);
    }
}
