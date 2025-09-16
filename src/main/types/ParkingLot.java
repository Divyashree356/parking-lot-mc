package main.types;

import java.util.HashMap;

public class ParkingLot {
    
    public int floor;
    public int slotsPerFloor;
    public HashMap<String, Integer> slotTypePerSlot;
    public HashMap<String, Integer> bookedSlots;


    public ParkingLot(int _floor, int _slotsPerFloor, HashMap<String, Integer> _slotTypePerSlot){
        HashMap<String, Integer> _bookedSlots = new HashMap<>();
        _bookedSlots.put("Compact", 0);
        _bookedSlots.put("Large", 0);
        _bookedSlots.put("Handicapped", 0);

        floor = _floor;
        slotsPerFloor = _slotsPerFloor;
        slotTypePerSlot = _slotTypePerSlot;
        bookedSlots = _bookedSlots;
    }

    
}
