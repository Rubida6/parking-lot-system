package com.rubida.parking_lot_system.model;

public class ParkingSpot {
    private String spotNumber;
    private VehicleType vehicleType;
    private Vehicle vehicle;
    private boolean occupied;

    public ParkingSpot(VehicleType vehicleType, String spotNumber) {
        this.vehicleType = vehicleType;
        this.spotNumber = spotNumber;
        this.vehicle = null;
        this.occupied = false;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public void parkVehicle(Vehicle vehicle)
    {
        this.vehicle = vehicle;
        this.occupied = true;
    }
    public void removeVehicle()
    {
        this.vehicle = null;
        this.occupied = true;
    }
}
