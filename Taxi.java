package taxdemo;

import java.util.List;
import java.util.ArrayList;

public class Taxi {
		private int id;
		private char currentspot;
		private int freetime;
		private int earnings;
		private List<Booking>bookings;
		
		Taxi(int id){
			this.id=id;
			this.currentspot='A';
			this.freetime=0;
			this.earnings=0;
			bookings=new ArrayList();
		}
		
		public boolean isfree( char pickup,int pickuptime) {
			int traveltime=Math.abs(pickup-currentspot);
			if(traveltime+freetime<=pickuptime) {
				return true;
			}
			else {
				return false;
			}
			
		}
		
		public void assignbookings(Booking b) {
			bookings.add(b);
			
		}
		public int getid() {return id;}
		public char getcurrentspot() {return currentspot;		}
		public int getfreetime() {return freetime;}
		public int getearnings() {return earnings;}
		public List<Booking>getbookings(){return bookings;}
		public void setFreetime(int freetime) {
			this.freetime=freetime;
		}
		public void setearnings(int earnings) {
			this.earnings=earnings;
		}
		public void setcurrentspot(char s) {
			this.currentspot=s;
		}

}
