package ParkingLotLLD.dto.services;

import ParkingLotLLD.dto.ParkingFloor;
import ParkingLotLLD.dto.ParkingLot;
import ParkingLotLLD.dto.repositories.ParkingLotRepository;

public class ParkingFloorService {
    public void displayAllBoardsForParkingLotID(int lotID){
        ParkingLot parkingLot = ParkingLotRepository.getParkingLotMap().get(lotID);

        for(ParkingFloor parkingFloor: parkingLot.getFloorList()){
            parkingFloor.getDisplayBoard().displayBoard(parkingFloor.getFloorNumber());
        }
    }

}
