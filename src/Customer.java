
public class Customer {
	private String customerID;
	private String customerName;
	private int phoneNum;
	
	Customer(String customerID,String customerName,int phoneNum){
		this.customerID=customerID;
		this.customerName=customerName;
		this.phoneNum=phoneNum;
	}
	
	//getter
	public String getcustomerID() {
		return customerID;
	}
	
	public String getcustomerName() {
		return customerName;
	}
	
	public int getphoneNum() {
		return phoneNum;
	}
	
	//setter
	
	public void setcustomerID(String customerID) {
		this.customerID=customerID;
	}
	
	public void setcustomerName(String customerName) {
		this.customerName=customerName;
	}
	
	public void setphoneNum(int phoneNum) {
		this.phoneNum=phoneNum;
	}
	
	
	public void displayDetails() {
		System.out.println("========CUSTOMER DETAILS========");
		System.out.println("Customer ID : "+customerID);
		System.out.println("Customer Name : "+customerName);
		System.out.println("Customer Phno. : "+phoneNum);

	}
	

}
