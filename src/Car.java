
public class Car extends Vehicle{
	
	int nOfSeats;
	String fuelType;
	
	Car(String vID, String vNo, String brand, String model,double rRate, boolean avail,int nSeat,String fType){
		
		super(vID,vNo,brand,model,rRate,avail);
		
		this.nOfSeats=nSeat;
		this.fuelType=fType;
	}
	
	//getter
	public int getnOfSeats() {
		return nOfSeats;
	}
	public String getFuelType() {
		return fuelType;
	}
	
	@Override
	public String getVehicleType() {
	    return "Car";
	}
	
	//setter
	public void setOfSeats(int nSeat) {
		this.nOfSeats=nSeat;
	}
	
	public void setFuelType(String fType) {
		this.fuelType=fType;
	}
	
	
	public double calculateRentalCost(int days) {
		Rental_Cost=getrentalRate() * days;
		return Rental_Cost;
		
	}
	
	public void displayDetails() {
		System.out.println("========CAR RENTAL DETAILS========");
		System.out.println("Car ID : "+getvehicleID());
		System.out.println("Car No : "+getvehicleNumber());
		System.out.println("Car Brand : "+getbrand());
		System.out.println("Car Model : "+getmodel());
		System.out.println("Car Rental Rate : "+getrentalRate());
		System.out.println("Is Available : "+getavailability());
		System.out.println();
		System.out.println("No. of Seats : "+getnOfSeats());
		System.out.println("Fuel Type : "+getFuelType());

}
	
	
	public void rentVechicle() {
	    System.out.println("No. of Seats : "+nOfSeats);
		System.out.println("Fuel Type : "+fuelType);
		System.out.println();
		System.out.println("Renting Car.......");
	}
	
	public void retrunVechicle() {
		System.out.println("Returning Car.......");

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

