package Parking_Lot_LLD.dto;

import Parking_Lot_LLD.account.ParkingAttendant;
import Parking_Lot_LLD.dto.parkingSpot.ParkingSpot;
import Parking_Lot_LLD.dto.vehicle.Vehicle;

public class EntryGate {
    int gateNumber;
    ParkingAttendant parkingAttendant;

    public EntryGate(ParkingAttendant parkingAttendant, int gateNumber) {
        this.parkingAttendant = parkingAttendant;
        this.gateNumber = gateNumber;
    }

    public Ticket createTicket(Vehicle vehicle, ParkingSpot parkingSpot){
        return this.parkingAttendant.createTicket(vehicle, parkingSpot);
    }
}
