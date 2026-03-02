package main;
import dao.VehicleDAO;
import daoimpl.VehicleDAOImpl;
import model.Vehicle;

import java.util.List;
import java.util.Scanner;

public class TrafficManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VehicleDAO vehicleDAO = new VehicleDAOImpl();

        while (true) {

            System.out.println("\n===== TRAFFIC MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();

                    System.out.print("Enter Vehicle Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Registration Number: ");
                    String reg = sc.nextLine();

                    Vehicle vehicle = new Vehicle(owner, type, reg);
                    vehicleDAO.addVehicle(vehicle);
                    break;

                case 2:
                    List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
                    for (Vehicle v : vehicles) {
                        System.out.println(
                            v.getVehicleId() + " | " +
                            v.getOwnerName() + " | " +
                            v.getVehicleType() + " | " +
                            v.getRegistrationNumber()
                        );
                    }
                    break;

                case 3:
                    System.out.println("Exiting Application...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
                    sc.close();
            }
        }
    }
}
