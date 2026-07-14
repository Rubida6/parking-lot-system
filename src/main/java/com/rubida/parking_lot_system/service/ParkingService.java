package com.rubida.parking_lot_system.service;

import com.rubida.parking_lot_system.model.*;

import java.util.List;
import java.util.ArrayList;

public class ParkingService {
    private ParkingLot parkingLot;
    private List<ParkingTicket> tickets;
    private int nextTicketId;

    public ParkingService(ParkingLot parkingLot) {
        this.tickets = new ArrayList<>();
        this.parkingLot = parkingLot;
        this.nextTicketId = 1;
    }

    public ParkingSpot findAvailableSpot(Vehicle vehicle)
    {
        for(ParkingSpot spot:parkingLot.getParkingSpots())
        {
            if(!spot.isOccupied() && spot.getVehicleType()==vehicle.getVehicleType())
                return spot;
        }
        return null;
    }
    public void parkVehicle(Vehicle vehicle)
    {
        ParkingSpot spot = findAvailableSpot(vehicle);
        if(spot==null) {
            System.out.print("Parking full");
            return;
        }
        spot.setOccupied(true);
        spot.setVehicle(vehicle);
        System.out.println("Vehicle " + vehicle.getVehicleNumber()
                + " parked at Spot " + spot.getSpotNumber());
        ParkingTicket ticket = new ParkingTicket(nextTicketId,vehicle,spot);
        tickets.add(ticket);
        nextTicketId++;
        System.out.println("Ticket Generated : " + ticket.getTicketId());
    }

    public void removeVehicle(String vehicleNumber)
    {
        for(ParkingSpot spot:parkingLot.getParkingSpots())
        {
            if(spot.isOccupied())
            {
                Vehicle vehicle = spot.getVehicle();
                if(vehicle.getVehicleNumber().equals(vehicleNumber)) {
                    spot.setOccupied(false);
                    spot.setVehicle(null);
                    System.out.println("Vehicle removed from spot"+spot.getSpotNumber());
                }

            }
        }
        System.out.println("Vehicle not found");
    }

    public void displayAvailableSpots()
    {
        System.out.println("Available parking Slots");
        for(ParkingSpot spot:parkingLot.getParkingSpots())
        {
            if(!spot.isOccupied())
            {
                System.out.println("Spot " + spot.getSpotNumber()
                        + " (" + spot.getVehicleType() + ")");

            }
        }
    }
    public void displayParkingStatus()
    {
        System.out.println("\n------Parking Status---- ");
        for(ParkingSpot spot:parkingLot.getParkingSpots())
        {
            System.out.print("Spot"+spot.getSpotNumber());
            System.out.print("| Type"+spot.getVehicleType());
            if(spot.isOccupied())
            {
                System.out.print("|Occupied |Vehicle "+spot.getVehicle().getVehicleNumber());
            }
            else
            {
                System.out.println("|Empty");
            }
        }
    }

    public void displayTickets() {

        System.out.println("\n------ Parking Tickets ------");

        for (ParkingTicket ticket : tickets) {

            System.out.println(
                    "Ticket ID : " + ticket.getTicketId()
                            + " | Vehicle : " + ticket.getVehicle().getVehicleNumber()
                            + " | Spot : " + ticket.getParkingSpot().getSpotNumber()
            );
        }
    }
}
