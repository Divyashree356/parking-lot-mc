package main.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import main.service.ParkVehicle;
import main.service.TicketService;
import main.service.ValidateParkingLot;
import main.types.ParkingLot;
import main.types.Ticket;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // ParkingLot pk = new ParkingLot();
        ValidateParkingLot vpl = new ValidateParkingLot();
        ParkVehicle pv = new ParkVehicle();
        TicketService ts = new TicketService();
        List<ParkingLot> pkList = new ArrayList<>();
        List<Ticket> tkList = new ArrayList<>();

        while (true) {

         

            String input = sc.nextLine();
            switch (input) {

                case "add_floor_info":
                    System.out.println("enter parking lot input");
                    System.out.println("enter floor number");
                    int floor = sc.nextInt();

                    System.out.println("enter slots");
                    int slotsPerFloor = sc.nextInt();

                    System.out.println("enter number of Compact slots");
                    int compactSlot = sc.nextInt();
                    System.out.println("enter number of Large slots");
                    int large = sc.nextInt();
                    System.out.println("enter number of Handicapped slots");
                    int handicapped = sc.nextInt();

                    HashMap<String, Integer> hm = new HashMap<>();
                    hm.put("Compact", compactSlot);
                    hm.put("Large", large);
                    hm.put("Handicapped", handicapped);

                    try {
                        vpl.validateInputPk(floor, slotsPerFloor, hm);
                        pkList.add(new ParkingLot(floor, slotsPerFloor, hm));
                        System.out.println("added floor info to parking lot");
                        System.out.println(pkList);
                        break;

                    } catch (Exception e) {
                        System.out.println(e);
                        break;
                    }
                
                case "park_vehicle": 
                    System.out.println("enter vehicle type");
                    String vehType = sc.nextLine();

                    System.out.println("enter vehicle number");
                    String vehNum = sc.nextLine();

                    try{
                    Optional<Ticket> tk = pv.canParkVehicle(vehNum, vehType, pkList);
                    if(tk.isPresent()){
                        Ticket parkedTk = tk.get();
                        tkList.add(parkedTk);
                        System.out.println("Vehicle parking ticket geneated");
                        break;
                    }
                    else {
                        System.out.println("No parking space");
                        break;
                    }
                    }
                    catch (Exception e){
                        System.out.println(e);
                        break;
                    }
                
                case "unpark_vehicle": 
                    System.out.println("enter ticketid");
                    String ticketid = sc.nextLine();
                    Ticket tk = ts.getTicketById(ticketid, tkList);
                    ParkingLot pk = vpl.getParkingByFloor(pkList, tk.parkedFloor);

                    int getBill = pv.unparkVehicle(tk, pk);
                    System.out.println(getBill);
                    break;
                
                case "show_parking_lot":
                    vpl.showParkingLot(pkList);
                    break;
                
                case "show_ticktes":
                    ts.showAllTickets(tkList);
                    break;
                
                    
                default:
                    break;

            }

        }

    }

}
