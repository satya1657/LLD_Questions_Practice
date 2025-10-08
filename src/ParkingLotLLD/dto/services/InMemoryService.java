package ParkingLotLLD.dto.services;

import ParkingLotLLD.dto.repositories.ParkingLotRepository;
import ParkingLotLLD.dto.repositories.TicketRepository;

public class InMemoryService {
    public InMemoryService() {
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        TicketRepository ticketRepository = new TicketRepository();
    }
}
