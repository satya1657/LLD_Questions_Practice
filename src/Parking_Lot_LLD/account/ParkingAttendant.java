package Parking_Lot_LLD.account;

import Parking_Lot_LLD.dto.Ticket;
import Parking_Lot_LLD.dto.parkingSpot.ParkingSpot;
import Parking_Lot_LLD.dto.vehicle.Vehicle;
import Parking_Lot_LLD.enums.Role;

import java.util.UUID;

public class ParkingAttendant extends Account{

    public ParkingAttendant(String name, String email) {
        super(name, email, Role.ATTENDANT);
    }

    public Ticket createTicket(Vehicle vehicle, ParkingSpot parkingSpot){
        return new Ticket(UUID.randomUUID().toString() ,vehicle,  parkingSpot);
    }


}
