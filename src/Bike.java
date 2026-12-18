
public class Bike extends Vehicle{

	String engineCapacity;
	boolean helmetAvailable;
	
    Bike(String vID, String vNo, String brand, String model,double rRate, boolean avail,String engineCapacity,boolean helmetAvailable){
		
		super(vID,vNo,brand,model,rRate,avail);
		
		this.engineCapacity=engineCapacity;
		this.helmetAvailable=helmetAvailable;
    	}
    
    //getter
    
    public String getEngineCapacity() {
    	return engineCapacity;
    }
    
    public boolean gethelmetAvailable() {
    	return helmetAvailable;
    }
    
    
    
    //setter
    
    public void setEngineCapacity(String EngineCapacity) {
    	this.engineCapacity=EngineCapacity;
    }
    
    public void sethelmetAvailable(boolean helmetAvailable) {
    	this.helmetAvailable=helmetAvailable;
    }
    
    
    
    
    public double calculateRentalCost(int days) {
		Rental_Cost=getrentalRate() * days;
		return Rental_Cost;
		
	}
    
    public void displayDetails() {
		System.out.println("========BIKE RENTAL DETAILS========");
		System.out.println("Bike ID : "+getvehicleID());
		System.out.println("Bike No : "+getvehicleNumber());
		System.out.println("Bike Brand : "+getbrand());
		System.out.println("Bike Model : "+getmodel());
		System.out.println("Bike Rental Rate : "+getrentalRate());
		System.out.println("Is Available : "+getavailability());
		System.out.println();
		System.out.println("Engine Capacity : "+getEngineCapacity());
		System.out.println("helmetAvailable : "+gethelmetAvailable());
    }
    
    
    
    public void rentVechicle() {
	    System.out.println("Engine Capacity : "+engineCapacity);
		System.out.println("helmetAvailable : "+helmetAvailable);
		System.out.println();
		System.out.println("Renting Bike.......");
	}
	
	public void retrunVechicle() {
		System.out.println("Returning Bike.......");

	}
	
	public String getVehicleType() {
	    return "Bike";
	}
	
	public void displayRows() {
	    System.out.printf("%-10s %-10s %-16s %-12s %-12s %-10.2f %-10s%n",
	        getvehicleID(),
	        getVehicleType(),
	        getvehicleNumber(),
	        getbrand(),
	        getmodel(),
	        getrentalRate(),
	        getavailability() ? "Available" : "Rented"
	    );
	}
    
    
    
    
    
}
