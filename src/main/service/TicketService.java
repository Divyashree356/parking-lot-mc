package main.service;

import java.util.List;

import main.types.*;

public class TicketService {

    public Ticket getTicketById(String ticketId, List<Ticket> tickets) {
        for (int i = 0; i < tickets.size(); i++) {
            Ticket tk = tickets.get(i);
            if (tk.ticketId.equals(ticketId)) {
                return tk;
            }
        }

        throw new ArrayIndexOutOfBoundsException("Unable to find ticket with id");
    }

    public void showAllTickets(List<Ticket> tkList ) {
        for (int i = 0; i < tkList.size(); i++) {
            Ticket tk = tkList.get(i);
            System.out.println("Ticket id " + tk.ticketId);
            System.out.println("Vehicle number " + tk.vehicleNumber);
            System.out.println("Vehicle type " + tk.vehicleType);
            System.out.println("Entry time " + tk.entryTime);
            System.out.println("Parked floor " + tk.parkedFloor);
            System.out.println();


        }
    }
}


// ticketId = _ticket_id;
// vehicleNumber = _vehicle_number;
// vehicleType = _vehicle_type;
// entryTime = _entry_time;
// parkedFloor = _floor;