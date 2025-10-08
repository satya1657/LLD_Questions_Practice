package Parking_Lot_LLD.services;

import Parking_Lot_LLD.dto.Ticket;
import Parking_Lot_LLD.repositories.TicketRepository;

public class TicketService {
    public void viewTicket(String ticketID){
        Ticket ticket = TicketRepository.getTicketMap().get(ticketID);
        ticket.viewTicket();
    }
}
