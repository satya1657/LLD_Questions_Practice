package ParkingLotLLD.dto.parkingSpot;

import ParkingLotLLD.dto.enums.SpotType;

public class BusSpot extends ParkingSpot {
    public BusSpot(String spotID) {
        super(spotID, SpotType.BUS);
    }
}
