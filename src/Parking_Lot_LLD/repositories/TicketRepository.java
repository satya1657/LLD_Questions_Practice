package Parking_Lot_LLD.repositories;

import Parking_Lot_LLD.dto.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {

    static Map<String, Ticket> ticketMap;

    public TicketRepository() {
        ticketMap = new HashMap<>();
    }

    public static Map<String, Ticket> getTicketMap() {
        return ticketMap;
    }

}
