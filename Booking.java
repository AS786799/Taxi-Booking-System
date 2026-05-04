package taxdemo;

public class Booking {
    private int id;
    private int droptime;
    private int charge;
    private Customer customer;

    public Booking(int id, int droptime, int charge, Customer customer) {
        this.id = id;
        this.droptime = droptime;
        this.charge = charge;
        this.customer = customer;
    }

    public int getid() { return id; }
    public int getdroptime() { return droptime; }
    public int getcharge() { return charge; }
    public Customer getcustomer() { return customer; }
    public int getcustomerId() { 	return this.customer.getcustomerId(); }
    public int getpickup() {return this.customer.getpickup();}
    public int getdrop() {return this.customer.getdrop();}
    public int getpickuptime() {return this.customer.getpickuptime();}

	public String getbookingId() {
		
		return null;
	}
}
