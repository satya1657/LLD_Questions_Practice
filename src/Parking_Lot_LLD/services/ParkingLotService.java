package Parking_Lot_LLD.services;

import Parking_Lot_LLD.dto.EntryGate;
import Parking_Lot_LLD.dto.ParkingFloor;
import Parking_Lot_LLD.dto.ParkingLot;
import Parking_Lot_LLD.account.ParkingAttendant;
import Parking_Lot_LLD.dto.parkingSpot.*;
import Parking_Lot_LLD.dto.vehicle.Vehicle;
import Parking_Lot_LLD.enums.SpotType;
import Parking_Lot_LLD.repositories.ParkingLotRepository;

import java.util.*;

public class ParkingLotService {

    ParkingLot parkingLot;

    public ParkingLotService(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public String createParkingLot(){
        int totalFloor = 3;

        for(int floor = 1; floor <= totalFloor; floor++){
            Map<SpotType, List<ParkingSpot>> spotMap = new HashMap<>();
            List<ParkingSpot> carSpotList = new ArrayList<>();
            for(int i=1;i<=3;i++){
                carSpotList.add(new CarSpot(floor+"_car_"+i ));
            }
            spotMap.put(SpotType.CAR , carSpotList);

            List<ParkingSpot> bikeSpotList = new ArrayList<>();
            for(int i=1;i<=3;i++){
                bikeSpotList.add(new BikeSpot(floor+"_bike_"+i ));
            }
            spotMap.put(SpotType.BIKE , bikeSpotList);

            List<ParkingSpot> truckSpotList = new ArrayList<>();
            for(int i=1;i<=3;i++){
                truckSpotList.add(new TruckSpot(floor+"_truck_"+i ));
            }
            spotMap.put(SpotType.TRUCK , truckSpotList);

            List<ParkingSpot> busSpotList = new ArrayList<>();
            for(int i=1;i<=3;i++){
                busSpotList.add(new BusSpot(floor+"_truck_"+i ));
            }
            spotMap.put(SpotType.TRUCK , busSpotList);

            ParkingFloor parkingFloor = new ParkingFloor(floor , spotMap);
            parkingFloor.updateDisplayBoard();
            this.parkingLot.addFloor(parkingFloor);
        }

        int totalEntryGate = 2;

        for(int i=0;i<totalEntryGate;i++){
            ParkingAttendant parkingAttendant = new ParkingAttendant("attendant_"+i, "attendant_"+i+"@gmail.com");
            EntryGate entryGate = new EntryGate(parkingAttendant , i);
            this.parkingLot.addEntryGate(entryGate);
        }

        ParkingLotRepository.getParkingLotMap().put(parkingLot.getLotID() , this.parkingLot);

        return "Parking lot created successfully with ID:"+parkingLot.getLotID()+ "and with address : "+parkingLot.getLotAddress();
    }

    public void parkVehicle(Vehicle vehicle, int gateNumber){
         String parkedStatus = this.parkingLot.parkVehicle(vehicle , gateNumber);
         System.out.println("Vehicle parking Status - "+parkedStatus);
    }

    public void unparkVehicle(String ticketID){
        String unparkedStatus = this.parkingLot.unparkVehicle(ticketID);
        System.out.println("Vehicle unParking Status - "+unparkedStatus);
    }



}
