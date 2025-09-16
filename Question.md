Problem Statement

    Design and implement a Parking Lot Management System that supports multiple floors, multiple slots, and different vehicle types. 
    The system should handle parking, unparking, and slot queries.


Functional Requirements

    Parking Lot Setup The parking lot has multiple floors, each floor has multiple slots.

    Slots can be of the following types:

        Compact (for bikes / small cars)

        Large (for SUVs / vans)

        Handicapped

Operations

    create_parking_lot <floors> <slots_per_floor>
    Initializes a parking lot with the given configuration.

    park_vehicle <vehicle_number> <vehicle_type>
    Allocates a slot and returns a ticket ID.

    unpark_vehicle <ticket_id>
    Frees the slot and calculates the parking fee.

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         <vehicle_type>
    Shows all free slots available for that vehicle type.

    display_occupied_slots <vehicle_type>
    Shows all currently occupied slots for that vehicle type.

Ticket Contains:

    Ticket ID (format: <floor_number>_<slot_number>)

    Vehicle number

    Vehicle type

    Entry time

Fee Calculation

    Flat ₹10 for the first 2 hours.

    ₹10 per additional hour beyond 2 hours.

Constraints

    Vehicles must be parked only in slots that match their type.

    If all slots for a type are full → print Parking Full.

    Ticket IDs must be unique and should map back to the slot.

    Must handle multiple vehicles being parked/unparked in sequence.

    Invalid ticket IDs must be handled gracefully with error messages.