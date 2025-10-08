package Parking_Lot_LLD.dto;



import Parking_Lot_LLD.dto.parkingSpot.ParkingSpot;
import Parking_Lot_LLD.dto.vehicle.Vehicle;
import Parking_Lot_LLD.enums.TicketStatus;
import Parking_Lot_LLD.repositories.TicketRepository;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    int lotID;
    String lotAddress;
    List<ParkingFloor> floorList;
    List<EntryGate> entryGateList;
    private static volatile ParkingLot parkingLotSingletonObject;

    private ParkingLot(int lotID, String lotAddress) {
        this.lotID = lotID;
        this.lotAddress = lotAddress;
        this.floorList = new ArrayList<>();
        this.entryGateList = new ArrayList<>();
    }

    public static ParkingLot getParkingLot(int lotID, String lotAddress){
        if(parkingLotSingletonObject == null){
            synchronized (ParkingLot.class) {
                if(parkingLotSingletonObject == null)
                    parkingLotSingletonObject = new ParkingLot(lotID, lotAddress);
            }
        }

        return parkingLotSingletonObject;
    }

    public int getLotID() {
        return lotID;
    }

    public String getLotAddress() {
        return lotAddress;
    }

    public List<ParkingFloor> getFloorList() {
        return floorList;
    }

    public List<EntryGate> getEntryGateList() {
        return entryGateList;
    }

    public void addFloor(ParkingFloor parkingFloor){
        this.floorList.add(parkingFloor);
    }

    public void addEntryGate(EntryGate entryGate){
        this.entryGateList.add(entryGate);
    }

    public String unparkVehicle(String ticketID){
        if(!TicketRepository.getTicketMap().containsKey(ticketID))
            return "No Such Ticket Found with ID - "+ticketID;

        Ticket ticket = TicketRepository.getTicketMap().get(ticketID);

        ticket.setTicketStatus(TicketStatus.INACTIVE);
        ParkingSpot parkingSpot = ticket.getParkingSpot();
        String spotID = parkingSpot.getSpotID();
        String[] temp = spotID.split("_");
        int floorID = Integer.parseInt(temp[0]);


        parkingSpot.setAvailable(true);
        parkingSpot.setVehicle(null);
        ParkingFloor parkingFloor = this.floorList.get(floorID-1);
        parkingFloor.updateDisplayBoard();
        TicketRepository.getTicketMap().remove(ticketID);
        return "unParked Successfully...";
    }

    public String parkVehicle(Vehicle vehicle, int gateNumber){
        try{
            ParkingSpot parkingSpot = null;
            ParkingFloor parkingFloorTemp = null;
            for(ParkingFloor parkingFloor : floorList){
                ParkingSpot tempSpot = parkingFloor.findAvailableParkingSpot(vehicle);
                if( tempSpot != null) {
                    parkingSpot = tempSpot;
                    parkingFloorTemp = parkingFloor;
                    break;
                }
            }
            if(parkingSpot == null)
                return "No Space to Park";

            parkingSpot.setAvailable(false);
            parkingSpot.setVehicle(vehicle);

            EntryGate gate = entryGateList.get(gateNumber);

            Ticket ticket = gate.createTicket(vehicle, parkingSpot);
            parkingFloorTemp.updateDisplayBoard();

            TicketRepository.getTicketMap().put(ticket.getTicketID() , ticket);
            return "Parked Successfully TicketID - "+ticket.getTicketID();

        }catch(Exception e){
            e.printStackTrace();
            return "Error Occurred...";
        }
    }
}
