package Parking_Lot_LLD.dto.parkingSpot;


import Parking_Lot_LLD.enums.SpotType;

public class BusSpot extends ParkingSpot {
    public BusSpot(String spotID) {
        super(spotID, SpotType.BUS);
    }
}
