package com.rubida.parking_lot_system.model;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingSpot> parkingSpots;

    public ParkingLot() {
        parkingSpots = new ArrayList<>();
    }
    public List<ParkingSpot> getParkingSpots()
    {
        return parkingSpots;
    }
    public void addParkingSpot(ParkingSpot parkingSpot)
    {
        parkingSpots.add(parkingSpot);
    }
}
