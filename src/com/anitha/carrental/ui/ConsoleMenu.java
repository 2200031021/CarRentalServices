// com/anitha/carrental/ui/ConsoleMenu.java
package com.anitha.carrental.ui;

import com.anitha.carrental.core.Vehicle;
import com.anitha.carrental.dao.CarDao;
import com.anitha.carrental.service.RentalService;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final RentalService service = new RentalService();
    private final CarDao carDao = new CarDao();

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. List Available Cars");
            System.out.println("2. Quote & Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = safeInt(scanner);
            switch (choice) {
                case 1 -> listCars();
                case 2 -> rentFlow(scanner);
                case 3 -> returnFlow(scanner);
                case 4 -> { System.out.println("Thank you!"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void listCars() {
        List<Vehicle> cars = carDao.listAvailable();
        if (cars.isEmpty()) {
            System.out.println("No cars available right now.");
            return;
        }
        System.out.printf("%-6s %-10s %-12s %-10s %-10s%n", "ID", "Brand", "Model", "Type", "Base/Day");
        for (Vehicle v : cars) {
            System.out.printf("%-6s %-10s %-12s %-10s %-10.2f%n",
                    v.getId(), v.getBrand(), v.getModel(), v.getType(), v.getBasePricePerDay());
        }
    }

    private void rentFlow(Scanner sc) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter your customer ID (e.g., CUS1): ");
        String customerId = sc.nextLine().trim();

        listCars();
        System.out.print("Enter Car ID to rent: ");
        String carId = sc.nextLine().trim();
        System.out.print("Days: ");
        int days = safeInt(sc);

        try {
            double quote = service.quotePrice(carId, customerId, days);
            System.out.printf("Quoted total: ₹%.2f%n", quote);
            System.out.print("Confirm rental (Y/N): ");
            String c = sc.nextLine().trim();
            if (c.equalsIgnoreCase("Y")) {
                int rentalId = service.rent(carId, customerId, name, days);
                System.out.println("Car rented! Rental ID: " + rentalId);
            } else {
                System.out.println("Cancelled.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void returnFlow(Scanner sc) {
        System.out.print("Enter Car ID to return: ");
        String carId = sc.nextLine().trim();
        try {
            service.returnCar(carId);
            System.out.println("Car returned successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private int safeInt(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException nfe) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
