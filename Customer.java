package taxdemo;
public class Customer {
	private int customerId;
	private char pickup;
	private char drop;
	private int pickuptime;
	 Customer(int customerId,char pickup,char drop,int pickuptime ){
		 this.customerId=customerId;
		 this.pickup=pickup;
		 this.drop=drop;
		 this.pickuptime=pickuptime;
	 }
	 public int getcustomerId() { return customerId; }
	 public char getpickup() { return pickup; }
	 public char getdrop() { return drop; }
	 public int getpickuptime() {return pickuptime;}

}

