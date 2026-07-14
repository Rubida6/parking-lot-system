package com.rubida.parking_lot_system.model;

public class ParkingTicket {
    private int ticketId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;

    public ParkingTicket(int ticketId, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }
}
