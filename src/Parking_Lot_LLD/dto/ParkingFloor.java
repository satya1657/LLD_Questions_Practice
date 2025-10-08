package Parking_Lot_LLD.dto;

import Parking_Lot_LLD.dto.parkingSpot.ParkingSpot;
import Parking_Lot_LLD.dto.vehicle.Vehicle;
import Parking_Lot_LLD.enums.SpotType;


import java.util.*;

public class ParkingFloor {
    int floorNumber;
    Map<SpotType, List<ParkingSpot>> parkingSpotMap;
    DisplayBoard displayBoard;

    public ParkingFloor(int floorNumber, Map<SpotType, List<ParkingSpot>> parkingSpotMap) {
        this.floorNumber = floorNumber;
        this.parkingSpotMap = parkingSpotMap;
        this.displayBoard = new DisplayBoard(new HashMap<>());
    }

    public ParkingSpot findAvailableParkingSpot(Vehicle vehicle){
        SpotType spotType = SpotType.valueOf(vehicle.getVehicleType().toString());
        System.out.println("Spot Type" + spotType);
        List<ParkingSpot> spotList = this.parkingSpotMap.get(spotType);
        for(ParkingSpot parkingSpot: spotList){
            if(parkingSpot.isAvailable()) return parkingSpot;
        }

        return null;
    }

    public DisplayBoard getDisplayBoard() {
        return displayBoard;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void updateDisplayBoard(){
        Map<SpotType, Integer> displayMap = new HashMap<>();
        for(SpotType key : this.parkingSpotMap.keySet()){
            List<ParkingSpot> list = parkingSpotMap.get(key);
            int count=0;
            for(ParkingSpot parkingSpot: list){
                if(parkingSpot.isAvailable()) count++;
            }
            displayMap.put(key, count);
        }
        this.displayBoard.updateDisplayBoard(displayMap);
    }
}
