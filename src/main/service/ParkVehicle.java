package main.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import main.types.ParkingLot;
import main.types.Ticket;

public class ParkVehicle {

    public Optional<Ticket> canParkVehicle(String vehicleNumber, String vehicleType, List<ParkingLot> pkList) {
        ValidateParkingLot vk = new ValidateParkingLot();

        if(pkList.isEmpty()) throw new ArrayIndexOutOfBoundsException("Empty parking lot");
        for (int i = 0; i < pkList.size(); i++) {
            ParkingLot pk = pkList.get(i);
            int totalSlotCount = pk.slotTypePerSlot.get(vehicleType);
            if (pk.bookedSlots.get(vehicleType) < totalSlotCount) {
                Date currTime = new Date();
                String ticketId = UUID.randomUUID().toString();

                if (vk.updateParkingInfo(pk, vehicleType)) {
                    Ticket tk = new Ticket(ticketId, vehicleNumber, vehicleType, currTime, pk.floor);
                    return Optional.of(tk);
                }

            }
        }
        return Optional.empty();
    }

    public int unparkVehicle(Ticket tk, ParkingLot pk) {
        pk.bookedSlots.put(tk.vehicleType, pk.bookedSlots.get(tk.vehicleType)-1);

        long entryTime = tk.entryTime.getTime();
        Date currTime = new Date();
        long leavingTime = currTime.getTime();

        long totalms = leavingTime - entryTime;
        int totalHours = (int)totalms / (1000 * 60 * 60); 

        int amount = (20 * totalHours);
        return (amount < 20 ? 20 : amount );

    }

    
}
