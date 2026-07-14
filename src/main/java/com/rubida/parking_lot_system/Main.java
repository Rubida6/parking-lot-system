package com.rubida.parking_lot_system;
import com.rubida.parking_lot_system.model.*;
import com.rubida.parking_lot_system.service.ParkingService;

public class Main {
    public static void main(String args[])
    {
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.addParkingSpot(new ParkingSpot(1, VehicleType.CAR);
        parkingLot.addParkingSpot(new ParkingSpot(2, VehicleType.CAR));
        parkingLot.addParkingSpot(new ParkingSpot(3, VehicleType.BIKE));
        ParkingService parkingService = new ParkingService(parkingLot);
        Vehicle car1 = new Vehicle("TN37AB1234", VehicleType.CAR);
        Vehicle bike1 = new Vehicle("TN38XY5678", VehicleType.BIKE);
        parkingService.parkVehicle(car1);
        parkingService.parkVehicle(bike1);
        parkingService.removeVehicle("TN37AB1234");
        parkingService.displayAvailableSpots();

        parkingService.parkVehicle(car1);

        parkingService.displayAvailableSpots();

        parkingService.removeVehicle("TN37AB1234");

        parkingService.displayAvailableSpots();

        parkingService.displayParkingStatus();

        parkingService.parkVehicle(car1);
        parkingService.parkVehicle(bike1);

        parkingService.displayTickets();

    }
}
