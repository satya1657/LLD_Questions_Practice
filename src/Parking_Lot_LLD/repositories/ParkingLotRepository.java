package Parking_Lot_LLD.repositories;

import Parking_Lot_LLD.dto.ParkingLot;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotRepository {
    static Map<Integer, ParkingLot> parkingLotMap;

    public ParkingLotRepository() {
        parkingLotMap = new HashMap<>();
    }

    public static Map<Integer, ParkingLot> getParkingLotMap() {
        return parkingLotMap;
    }

}
