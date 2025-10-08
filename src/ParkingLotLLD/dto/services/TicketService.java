package ParkingLotLLD.dto.services;

import ParkingLotLLD.dto.Ticket;
import ParkingLotLLD.dto.repositories.TicketRepository;

public class TicketService {
    public void viewTicket(String ticketID){
        Ticket ticket = TicketRepository.getTicketMap().get(ticketID);
        ticket.viewTicket();
    }
}
