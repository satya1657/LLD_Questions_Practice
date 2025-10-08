package ParkingLotLLD.dto.account;

import ParkingLotLLD.dto.Ticket;
import ParkingLotLLD.dto.parkingSpot.ParkingSpot;
import ParkingLotLLD.dto.vehicle.Vehicle;
import ParkingLotLLD.dto.enums.Role;

import java.util.UUID;

public class ParkingAttendant extends Account{

    public ParkingAttendant(String name, String email) {
        super(name, email, Role.ATTENDANT);
    }

    public Ticket createTicket(Vehicle vehicle, ParkingSpot parkingSpot){
        return new Ticket(UUID.randomUUID().toString() ,vehicle,  parkingSpot);
    }


}
