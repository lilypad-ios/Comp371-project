import java.util.Objects;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;

//variables can be overwritten (not final), except bookingId
public final class Booking {
	private final int bookingId;
	private int userId;
	private int overrideUserId; //0 or other userId
//	private int roomId;
	private boolean override;
	private Timeslot timeslot; //maybe timeslotId.
	private BookingStatus bookingStatus;
	public enum BookingStatus {
		BOOKED,
		CANCELLED,
		OVERRIDDEN,
		OPEN
	};
//	private final List<Loan> loans = new ArrayList<>();
//    private int nextLoanNumber = 1;

	//as above
	public Booking(int bookingId, int userId, int overrideUserId, boolean override, Timeslot timeslot, BookingStatus bookingStatus) {	
		this.bookingId = bookingId;
		this.userId = userId;
		this.overrideUserId = overrideUserId;
		//this.room_id = room_id;
		this.override = override;
		this.timeslot = timeslot; //timeslot_id;
		this.bookingStatus = bookingStatus;
	
	}
	
	
//	public boolean isAvailable() {
//		if (bookingStatus != BookingStatus.BOOKED) {
 //           System.out.println("Booking " + this.bookingId + " is not available.");
 //       }
//	}

	//update
	public void createBooking() {
		if (bookingStatus == BookingStatus.OPEN) {
			bookingStatus = BookingStatus.BOOKED;
		}
	}
	public void cancelBooking() {
		bookingStatus = BookingStatus.CANCELLED;
	}
	public void overrideBooking() {
		bookingStatus = BookingStatus.OVERRIDDEN;
	}
	
	

	
	
public int getBookingId() {
	return bookingId;
}
public int getUserId() {
	return userId;
}
public int getOverrideUserId() {
	return overrideUserId;
}
public boolean isBookingOverridden() {
	return override;
}
public Timeslot getTimeslot() {
	return timeslot;
}
public BookingStatus getBookingStatus() {
	return bookingStatus;
}

//@Override
//public String toString() {
//	
//}















	
	
	
	
	
	
	
	
	
	

}