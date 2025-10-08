package Parking_Lot_LLD.services;

import Parking_Lot_LLD.repositories.ParkingLotRepository;
import Parking_Lot_LLD.repositories.TicketRepository;

public class InMemoryService {
    public InMemoryService() {
        ParkingLotRepository parkingLotRepository = new ParkingLotRepository();
        TicketRepository ticketRepository = new TicketRepository();
    }
}
