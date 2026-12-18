
public abstract class Vehicle {

    private String vehicleID;
    private String vehicleNumber;
//    private String vehcileType;
    private String brand;
    private String model;
    private double rentalRate;
    private boolean availability;
    double Rental_Cost;

    Vehicle(String vID, String vNo, String brand, String model,
            double rRate, boolean avail) {

        this.vehicleID = vID;
        this.vehicleNumber = vNo;
        this.brand = brand;
        this.model = model;
        this.rentalRate = rRate;
        this.availability = avail;
    }

    // Getters

    public String getvehicleID() {
        return vehicleID;
    }
//    public String getvehicletype() {
//        return vehcileType;
//    }
    
    

    public String getvehicleNumber() {
        return vehicleNumber;
    }

    public String getbrand() {
        return brand;
    }

    public String getmodel() {
        return model;
    }

    public double getrentalRate() {
        return rentalRate;
    }

    public boolean getavailability() {
        return availability;
    }

    // Setters

    public void setvehicleID(String vehicleID) {
        this.vehicleID = vehicleID;
    }
    
//    public void setvehicleType(String vehcileType) {
//        this.vehcileType = vehcileType;
//    }

    public void setvehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setbrand(String brand) {
        this.brand = brand;
    }

    public void setmodel(String model) {
        this.model = model;
    }

    public void setrentalRate(double rentalRate) {
        this.rentalRate = rentalRate;
    }

    public void setavailability(boolean availability) {
        this.availability = availability;
    }

    // Abstract method
    public abstract void displayDetails();
    
    public abstract void displayRows();
    
    public abstract void rentVechicle();
    
    public abstract void retrunVechicle();
    
    public abstract double calculateRentalCost(int days);
    
    public abstract String getVehicleType();
    
}
