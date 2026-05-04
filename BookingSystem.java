package taxdemo;
import java.util.List;
import java.util.ArrayList;

public class Bookisys {
    private List<Taxi> taxis;
    int bookingId = 1;

    Bookisys(int taxicount) {
        taxis = new ArrayList<>();
        for (int i = 1; i <= taxicount; i++) {
            taxis.add(new Taxi(i));
        }
    }

    private int calculatecharges(char pickup, char drop) {
        int distance = Math.abs(pickup - drop) * 15;
        int charge = 100;
        distance -= 5;
        charge += distance * 10;
        return charge;
    }

    Taxi findtaxi(char pickup, int pickuptime) {
        List<Taxi> freetaxis = new ArrayList<>();
        for (Taxi t : taxis) {
            if (t.isfree(pickup, pickuptime)) {
                freetaxis.add(t);
            }
        }

        if (freetaxis.isEmpty()) {
            return null;
        }

        int mindistance = Integer.MAX_VALUE;
        for (Taxi t : freetaxis) {
            int distance = Math.abs(pickup - t.getcurrentspot());
            if (distance < mindistance) {
                mindistance = distance;
            }
        }

        List<Taxi> closest = new ArrayList<>();
        for (Taxi t : freetaxis) { // ✅ FIXED: loop over freetaxis
            int distance = Math.abs(pickup - t.getcurrentspot());
            if (distance == mindistance) {
                closest.add(t);
            }
        }

        if (closest.isEmpty()) {
            return null;
        }

        Taxi selected = closest.get(0);
        for (Taxi t : closest) {
            if (t.getearnings() < selected.getearnings()) {
                selected = t;
            }
        }

        return selected;
    }

    void booktaxi(Customer c) {
        Taxi selected = findtaxi(c.getpickup(), c.getpickuptime());
        if (selected == null) {
            System.out.println("No taxis are available");
            return;
        }

        int traveltime = Math.abs(c.getpickup() - c.getdrop());
        int droptime = c.getpickuptime() + traveltime;
        int charge = calculatecharges(c.getpickup(), c.getdrop());

        Booking booking = new Booking(bookingId, droptime, charge, c);
        bookingId++;

        selected.assignbookings(booking);
        selected.setFreetime(droptime);
        selected.setearnings(selected.getearnings()+charge);
        selected.setcurrentspot(c.getdrop());
        System.out.println("Taxi " + selected.getid() + " is allocated");
    }
    void displaytaxi() {
        for (Taxi t : taxis) {
            System.out.println("Taxi-" + t.getid() + " Total Earnings: Rs." + t.getearnings());
            System.out.println("BookingID\tCustomerID\tFrom\tTo\tPickupTime\tDropTime\tAmount");

            for (Booking b : t.getbookings()) {
                Customer c = b.getcustomer();
                System.out.println(
                    b.getid() + "\t\t" +
                    c.getcustomerId() + "\t\t" +
                    c.getpickup() + "\t" +
                    c.getdrop() + "\t" +
                    c.getpickuptime() + "\t\t" +
                    b.getdroptime() + "\t\t" +
                    b.getcharge()
                );
            }
            System.out.println();
        }
    }

    }

