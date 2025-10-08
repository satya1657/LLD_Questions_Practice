package ParkingLotLLD.dto;

import ParkingLotLLD.dto.account.ParkingAttendant;
import ParkingLotLLD.dto.parkingSpot.ParkingSpot;
import ParkingLotLLD.dto.vehicle.Vehicle;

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
