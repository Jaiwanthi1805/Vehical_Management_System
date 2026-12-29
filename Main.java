import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Vehicle v1 = new Vehicle();

        Vehicle v2 = new Vehicle(101, "Toyota", "Innova", "Car", 2500, true);

        Vehicle v3 = new Vehicle(102, "Honda", "Activa", "Bike", 500, true);

        Vehicle v4 = new Vehicle(103, "Hyundai", "Creta", "Car", 2000, false);

        Vehicle v5 = new Vehicle(104, "Royal Enfield", "Classic 350", "Bike", 800, true);

        Vehicle[] vehicles = new Vehicle[50];
        vehicles[0] = v2;
        vehicles[1] = v3;
        vehicles[2] = v4;
        vehicles[3] = v5;

        int count = 4;
        int choice = 0;

        while (choice != 6) {
            System.out.println(" VEHICLE RENTAL MANAGEMENT SYSTEM ");
            System.out.println("1. Display All Vehicles");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search Vehicle by ID");
            System.out.println("4. Update Rental Price");
            System.out.println("5. Update Availability");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n--- All Vehicle Details ---");
                    for (int i = 0; i < count; i++) {
                        vehicles[i].displayDetails();
                    }
                    break;

                case 2:

                    System.out.println("\n--- Available Vehicles ---");
                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].getIsAvailable()) {
                            vehicles[i].displayDetails();
                        }
                    }
                    break;

                case 3:

                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].getVehicleId() == searchId) {
                            System.out.println("Vehicle Found!");
                            vehicles[i].displayDetails();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Vehicle Not Found!");
                    }
                    break;

                case 4:

                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();
                    boolean priceFound = false;

                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].getVehicleId() == id) {
                            System.out.print("Enter New Rental Price: ");
                            double price = sc.nextDouble();
                            vehicles[i].setRentalPrice(price);
                            vehicles[i].displayDetails();
                            priceFound = true;
                            break;
                        }
                    }
                    if (!priceFound) {
                        System.out.println("Vehicle Not Found!");
                    }
                    break;

                case 5:

                    System.out.print("Enter Vehicle ID: ");
                    int updateId = sc.nextInt();

                    boolean availabilityFound = false;

                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].getVehicleId() == updateId) {
                            System.out.println("1. Available");
                            System.out.println("2. Not Available");
                            System.out.print("Enter Status: ");
                            int status = sc.nextInt();

                            if (status == 1) {
                                vehicles[i].updateAvailability(true);
                            } else if (status == 2) {
                                vehicles[i].updateAvailability(false);
                            } else {
                                System.out.println("Invalid Status!");
                            }
                            vehicles[i].displayDetails();
                            availabilityFound = true;
                            break;
                        }
                    }
                    if (!availabilityFound) {
                        System.out.println("Vehicle Not Found!");
                    }
                    break;

                case 6:

                    System.out.println("Exiting Vehicle Rental System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}