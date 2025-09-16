package main.types;

import java.util.Date;

public class Ticket {

    public String ticketId;
    public String vehicleNumber;
    public String vehicleType;
    public Date entryTime;
    public int parkedFloor;


    public Ticket(String _ticket_id, String _vehicle_number, String _vehicle_type, Date _entry_time, int _floor){
        ticketId = _ticket_id;
        vehicleNumber = _vehicle_number;
        vehicleType = _vehicle_type;
        entryTime = _entry_time;
        parkedFloor = _floor;
    }

    // public Ticket getTicketById(String ticketId, List<Ticket> tickets){
    //     for (int i = 0; i < tickets.size(); i++){
    //         Ticket tk = tickets.get(i);
    //         if (tk.ticketId == ticketId) return tk;
    //     }

    //     throw new ArrayIndexOutOfBoundsException("Unable to find ticket with id");
    // }

    // public void showAllTickets(Ticket[] tickets){
    //     for(int i=0; i < tickets.length; i++){
    //         System.out.println(tickets[i]);
    //     }
    // }
    
    
}
