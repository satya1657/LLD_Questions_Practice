package Parking_Lot_LLD.services;

import Parking_Lot_LLD.dto.ParkingFloor;
import Parking_Lot_LLD.dto.ParkingLot;
import Parking_Lot_LLD.repositories.ParkingLotRepository;


public class ParkingFloorService {
    public void displayAllBoardsForParkingLotID(int lotID){
        ParkingLot parkingLot = ParkingLotRepository.getParkingLotMap().get(lotID);

        for(ParkingFloor parkingFloor: parkingLot.getFloorList()){
            parkingFloor.getDisplayBoard().displayBoard(parkingFloor.getFloorNumber());
        }
    }

}
