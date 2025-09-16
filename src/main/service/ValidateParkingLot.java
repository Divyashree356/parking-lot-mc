package main.service;

import java.util.HashMap;
import java.util.List;
import main.types.ParkingLot;

public class ValidateParkingLot {

    public boolean validateInputPk(int floor, int slots, HashMap<String, Integer> typeOfSlots) {

        if (typeOfSlots.get("Compact") + typeOfSlots.get("Large") + typeOfSlots.get("Handicapped") != slots) {
            throw new IllegalArgumentException("Sum of individual slots are different then given");
        }
        return true;
    }

    public boolean updateParkingInfo(ParkingLot pk, String slotType) {
        // Logic to be implemented here.
    
        int totalSlots = pk.slotTypePerSlot.get(slotType);
        if (pk.bookedSlots.get(slotType) < totalSlots) {
            int currSlots = pk.bookedSlots.get(slotType);
            pk.bookedSlots.put(slotType, currSlots + 1);
            return true;

        }
        return false;
    }


    public ParkingLot getParkingByFloor(List<ParkingLot> pkList, int floor){
        for(int i=0; i < pkList.size(); i++){
            ParkingLot pk = pkList.get(i);
            if (pk.floor == floor) return pk;
        }
        throw new ArrayIndexOutOfBoundsException("Unable to find floor with given input");
    }

    public void showParkingLot(List<ParkingLot> pkList){
        System.out.println("-----PARKING LOT-----");
        System.out.println(pkList.size());
        for(int i =0 ; i < pkList.size(); i++){
            ParkingLot pk = pkList.get(i);
            System.out.println("Parking floor -> " + pk.floor);
            System.out.println("No of slots in that parking -> " + pk.slotsPerFloor);
            System.out.println("Slots info -> " + pk.slotTypePerSlot);
            System.out.println("");
        }
        System.out.println("-----END-----");
    }
    
}
