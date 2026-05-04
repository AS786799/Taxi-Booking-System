package taxdemo;

public class main {
	public static void main(String[]args) {
		Customer c1=new Customer(1,'A','B',9);
		Customer c2=new Customer(2,'B','D',9);
		Customer c3=new Customer(3,'B','C',12);
		 Bookisys bookingsystem=new Bookisys(4);
		 bookingsystem.booktaxi(c1);
		 bookingsystem.booktaxi(c2);
		 bookingsystem.booktaxi(c3);
		 bookingsystem.displaytaxi();
		
	}

}
