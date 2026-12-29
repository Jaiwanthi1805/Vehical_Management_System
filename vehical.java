class Vehicle {
    private int vehicleId;
    private String brand;
    private String model;
    private String vehicleType;
    private double rentalPrice;
    private boolean isAvailable;

    public Vehicle() {
        vehicleId = 0;
        brand = "Unknown";
        model = "Unknown";
        vehicleType = "Car";
        rentalPrice = 0.0;
        isAvailable = false;
    }

    public Vehicle(int vehicleId, String brand, String model,String vehicleType, double rentalPrice, boolean isAvailable) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.vehicleType = vehicleType;
        this.rentalPrice = rentalPrice;
        this.isAvailable = isAvailable;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        if (vehicleId > 0) {
            this.vehicleId = vehicleId;
        } else {
            System.out.println("Invalid Vehicle ID!");
        }
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty()) {
            this.brand = brand;
        } else {
            System.out.println("Brand cannot be empty!");
        }
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model != null && !model.trim().isEmpty()) {
            this.model = model;
        } else {
            System.out.println("Model cannot be empty!");
        }
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        if (vehicleType != null &&
            (vehicleType.equalsIgnoreCase("Car") ||
             vehicleType.equalsIgnoreCase("Bike"))) {

            this.vehicleType = vehicleType;
        } else {
            System.out.println("Vehicle type must be Car or Bike!");
        }
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        if (rentalPrice > 0) {
            this.rentalPrice = rentalPrice;
        } else {
            System.out.println("Rental price must be greater than zero!");
        }
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void displayDetails() {

        System.out.println("Vehicle ID      : " + vehicleId);
        System.out.println("Brand           : " + brand);
        System.out.println("Model           : " + model);
        System.out.println("Vehicle Type    : " + vehicleType);
        System.out.println("Rental Price    : Rs." + rentalPrice);
        System.out.println("Availability    : " + (isAvailable ? "Available" : "Not Available"));
        System.out.println("--------------------------------");
    }

    public void checkAvailability() {

        if (isAvailable) {
            System.out.println("Vehicle is Available");
        } else {
            System.out.println("Vehicle is Not Available");
        }
    }

    public void updateAvailability(boolean status) {
        isAvailable = status;
        System.out.println("Availability Updated Successfully!");
    }
}