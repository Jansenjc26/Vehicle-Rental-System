import java.util.*;

public class VehicleRentalSystem {
	public static void main(String[] ar) {
		int ch;
		String vehcileType;
		
		Scanner scn = new Scanner(System.in);
		Vehicle selectedVehicle = null;
		
		ArrayList<Vehicle> vehicles = new ArrayList<>();
		ArrayList<Rental> rentals = new ArrayList<>();
		ArrayList<Customer> customers = new ArrayList<>();
		
		do {
			System.out.println();
		System.out.println("=====================");
		System.out.println("Vehicle Rental System");
		System.out.println("=====================");
		System.out.println();
		System.out.println("1. Add Vehicle");
		System.out.println("2. Display All Vehicles ");
		System.out.println("3. Display Available Vehicles");
		System.out.println("4. Rent Vehicle");
		System.out.println("5. Return Vehicle");
		System.out.println("6. Calculate Rental Cost ");
		System.out.println("7. Exit");
		System.out.println();
		System.out.print("Enter Your Choice : ");
		ch=scn.nextInt();
		scn.nextLine();
		
		switch (ch) {

	    case 1:
	    	
	    	System.out.print("Enter Vehicle Type : ");
	    	vehcileType = scn.nextLine();
	    	
	    	
	    	if (!vehcileType.equalsIgnoreCase("car") && !vehcileType.equalsIgnoreCase("bike")) {

	    		    System.out.println("Invalid Entry..!");

	    		}
	    	
	    	System.out.print("Enter Vehicle ID : ");
	    	String id = scn.nextLine();
	    	
	    	System.out.print("Enter Vehicle Number : ");
	    	String number = scn.nextLine();
	    	
	    	
	    	System.out.print("Enter Brand : ");
	    	String brand = scn.nextLine();
	    	
	    	System.out.print("Enter Model : ");
	    	String model = scn.nextLine();
	    	
	    	System.out.print("Enter Rental Rate Per Day : ");
	    	double rpd = scn.nextDouble();
	    	
		    	if(vehcileType.equalsIgnoreCase("car")) {
		    		
		    		System.out.print("Enter Number of Seats : ");
			    	int seatno = scn.nextInt();
			    	scn.nextLine();
			    	
			    	System.out.print("Enter Fuel Type : ");
			    	String ftype = scn.nextLine();
			    	boolean avail=true;
			    	
			    	
			    	Car car = new Car(id, number, brand, model, rpd, avail, seatno, ftype);
			    	vehicles.add(car);
			    	
			    	System.out.println();
			    	System.out.println("Car added Succesfully...");
			    	
		    	}
		    	else if(vehcileType.equalsIgnoreCase("bike")) {
		    		scn.nextLine();
		    		System.out.println("Enter Engine Capacity  : ");
			    	String engine = scn.nextLine();
			    	
		    		System.out.println("Is Helmet Available? : ");
		    		boolean helmet = scn.nextBoolean();
		    		boolean avail=true;
			    	
		    		Bike bike = new Bike(
	                            id, number, brand, model, rpd,avail, engine, helmet
	                        );
		    		vehicles.add(bike);
		    		
		    		System.out.println();
		    		System.out.println("Bike added Succesfully...");
		    		
		    	}
		    	
		    	
	        break;

	    case 2:
	    	
	    	System.out.println("Displaying All vehicles");
	    	System.out.printf("%-10s %-10s %-16s %-12s %-12s %-10s %-10s%n",
	    		    "ID", "Type", "Number", "Brand", "Model", "Rate", "Status");
	    	for(int i = 0; i < vehicles.size(); i++) {
	    		 
	    		vehicles.get(i).displayRows();
	    		
	    	    System.out.println();
	    	}
	        
	        break;

	    case 3:
	    	System.out.println("Displaying Available vehicles");
	    	
	    	System.out.printf("%-10s %-10s %-16s %-12s %-12s %-10s %-10s%n",
	    		    "ID", "Type", "Number", "Brand", "Model", "Rate", "Status");
		    	for(int i = 0; i < vehicles.size(); i++) {
		    		if(vehicles.get(i).getavailability()==true) { 
		    		vehicles.get(i).displayRows();
		    		
		    	    System.out.println();
		    	}
	    	}
	        
	        break;
	        
	    case 4:
	    	System.out.println("Enter Customer ID : ");
	    	String customerID = scn.nextLine();
	    	
	    	System.out.println("Enter Customer Name : ");
	    	String customerName = scn.nextLine();
	    	
	    	System.out.println("Enter Phone No : ");
	    	int customerNo = scn.nextInt();
	    	scn.nextLine();
	    	
	    	System.out.println("Enter Vehicle ID : ");
	    	String vID = scn.nextLine();
	    	
	    	System.out.println("Enter No of Rental Days : ");
	    	int rdays=scn.nextInt();
	    	scn.nextLine();
	    	
	    	
	    	boolean isvID = false;
	    	boolean isRented = false;
	    	
	    	
	    	//validation-1
	    	for(int i = 0; i < vehicles.size(); i++) {
		    	if(vehicles.get(i).getvehicleID().equals(vID)) {
		    	    selectedVehicle = vehicles.get(i);
		    	    isvID = true;
		    	    break;
		    	}
	    	}
	    	
	    	//validation-2
	    	if(selectedVehicle != null) {
	    	    if(!selectedVehicle.getavailability()) {
	    	        isRented = true;
	    	    }
	    	}
	    	if(isvID!=true && selectedVehicle == null ) {
	    		System.out.println("Invalid ID..!");
	    	}
	    	else if(isRented==true) {
	    		System.out.println("The Vehicle is Rented..");
	    	}
	    	else if(rdays<=0) {
	    		System.out.println("Number of rental days must be greater than 0");
	    	}
	    	else {
		    	Customer cus = new Customer(customerID, customerName, customerNo);
		        customers.add(cus);
		        
		    	Rental ren = new Rental(vID, cus, selectedVehicle, rdays);
	
		    	rentals.add(ren);
	
		    	selectedVehicle.setavailability(false);
	
//		    	for(int i = 0; i < vehicles.size(); i++) {
		    		 
		    		ren.displayRentalDetails();
		    		
		    	    System.out.println();
//		    	}
	    	
	    	}
	    	
	    	
	    	break;
	    	
            case 5:
	 	    	boolean isRetrunVID=false;
		    	
		    	System.out.println("Enter Vehicle ID : ");
		    	String returnVID = scn.nextLine();
		    	
		    	for(int i = 0; i < vehicles.size(); i++) {
			    	if(vehicles.get(i).getvehicleID().equals(returnVID)) {
			    	    selectedVehicle = vehicles.get(i);
			    	    isRetrunVID = true;
			    	    break;
			    	}
		    	}
		    	if(isRetrunVID!=true){
		    		System.out.println("Invald ID");
		    		
		    	}
		    	else if(selectedVehicle.getavailability()==true) {
		    		System.out.println("The Vehicle was not rented..!");
		    	}
		    	else if(selectedVehicle.getavailability()!=true) {
		    		selectedVehicle.setavailability(true);
		    		System.out.println("The Vehicle has been Returned..!");
		    	}
		    	
	    	
	    	break;
	    	
            case 6:
            	System.out.println("Enter Vehicle ID : ");
            	String calcuVID = scn.nextLine();
            	
            	System.out.println("Enter No of Rental Days : ");
    	    	int rentDays=scn.nextInt();
    	    	scn.nextLine();
    	    	
    	    	boolean isviD = false;
    	    	boolean isthisRented = false;
    	    	
    	    	
    	    	//validation-1
    	    	for(int i = 0; i < vehicles.size(); i++) {
    		    	if(vehicles.get(i).getvehicleID().equals(calcuVID)) {
    		    	    selectedVehicle = vehicles.get(i);
    		    	    isviD = true;
    		    	    break;
    		    	}
    	    	}
    	    	
    	    	//validation-2
    	    	if(selectedVehicle != null) {
    	    	    if(!selectedVehicle.getavailability()) {
    	    	        isthisRented = true;
    	    	    }
    	    	}
    	    	if(isviD!=true && selectedVehicle == null ) {
    	    		System.out.println("Invalid ID..!");
    	    	}
    	    	else if(isthisRented==true) {
    	    		System.out.println("The Vehicle is Rented..");
    	    	}
    	    	else if(rentDays<=0) {
    	    		System.out.println("Number of rental days must be greater than 0");
    	    	}
    	    	else {
    		    		System.out.println("Final Rental Cost : "+selectedVehicle.calculateRentalCost(rentDays));
    		    	    System.out.println();
    		    	 }
            	
            break;	
	    	

	    default:
	        
	}

		}while(ch!=7);
		
		
		System.out.println("Thank you..! Have a nice day..!");
		
		
		
  }
}
