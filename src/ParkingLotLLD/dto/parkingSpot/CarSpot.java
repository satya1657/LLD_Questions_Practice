package ParkingLotLLD.dto.parkingSpot;

import ParkingLotLLD.dto.enums.SpotType;

public class CarSpot extends ParkingSpot {
    public CarSpot(String spotID) {
        super(spotID, SpotType.CAR);
    }
}
