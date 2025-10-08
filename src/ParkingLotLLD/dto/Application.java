package ParkingLotLLD.dto;

import ParkingLotLLD.dto.vehicle.Vehicle;
import ParkingLotLLD.dto.services.InMemoryService;
import ParkingLotLLD.dto.services.ParkingFloorService;
import ParkingLotLLD.dto.services.ParkingLotService;
import ParkingLotLLD.dto.services.TicketService;
import ParkingLotLLD.dto.utility.VehicleFactory;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        ParkingLot parkingLot = ParkingLot.getParkingLot(1,"Panipat, Haryana");
        InMemoryService inMemoryService = new InMemoryService();
        ParkingLotService parkingLotService = new ParkingLotService(parkingLot);
        ParkingFloorService parkingFloorService = new ParkingFloorService();
        VehicleFactory vehicleFactory = new VehicleFactory();
        TicketService ticketService = new TicketService();
        Scanner sc = new Scanner(System.in);

        while(true){
            String[] command = sc.nextLine().trim().split(" ");

            switch (command[0]){
                case "create_lot":
                        String result = parkingLotService.createParkingLot();
                        System.out.println("Parking Lot creation status - "+result);
                        break;
                case "display_board":
                        parkingFloorService.displayAllBoardsForParkingLotID(1);
                        break;
                case "park_vehicle": //park_vehicle BUS HR2995 gate 1
                        Vehicle vehicle = vehicleFactory.getVehicle(command[1],command[2]);
                        parkingLotService.parkVehicle(vehicle,Integer.parseInt(command[4]));
                        break;
                case "unpark_vehicle":
                        parkingLotService.unparkVehicle(command[1]);
                        break;
                case "view_ticket":
                    ticketService.viewTicket(command[1]);
                    break;
                case "quit":
                        System.out.println("Exiting...");
                        System.exit(0);
                        break;
                default:
                    System.out.println("Invalid Command "+command[0]);
            }
        }

    }
}
