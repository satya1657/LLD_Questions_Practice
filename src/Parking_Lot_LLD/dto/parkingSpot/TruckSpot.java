package Parking_Lot_LLD.dto.parkingSpot;


import Parking_Lot_LLD.enums.SpotType;

public class TruckSpot extends ParkingSpot {
    public TruckSpot(String spotID) {
        super(spotID, SpotType.TRUCK);
    }
}
