
public class Rental {

    private String rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private int numberOfDays;
    private double totalCost;

    // Constructor
    public Rental(String rentalId, Customer customer, Vehicle vehicle,int numberOfDays) {

        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.numberOfDays = numberOfDays;
        
    }

    // Getters

    public String getRentalId() {
        return rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public double getTotalCost() {
        return totalCost;
    }

    // Setters

    public void setRentalId(String rentalId) {
        this.rentalId = rentalId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    // Display method

    public void displayRentalDetails() {
    	

        System.out.println("Rental ID: " + "R."+rentalId);
        System.out.println("Customer: " + customer.getcustomerName());
        System.out.println("Vehicle: " + vehicle.getbrand() + vehicle.getmodel());
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Total Cost: " + vehicle.calculateRentalCost(numberOfDays));
    }
}

