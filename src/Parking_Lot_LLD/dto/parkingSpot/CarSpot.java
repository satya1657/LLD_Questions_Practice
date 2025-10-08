package Parking_Lot_LLD.dto.parkingSpot;


import Parking_Lot_LLD.enums.SpotType;

public class CarSpot extends ParkingSpot {
    public CarSpot(String spotID) {
        super(spotID, SpotType.CAR);
    }
}
