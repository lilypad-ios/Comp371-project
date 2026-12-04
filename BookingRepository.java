import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Access to the booking database. It only stores and finds bookings and log entries; it never builds them.
// The database is not added yet, so everything is kept in memory for now.
public final class BookingRepository {

	// ---------- Fields ----------

	private final List<Booking> bookings = new ArrayList<>();
	private final List<Booking> heldBookings = new ArrayList<>(); // cancelled overriding bookings whose timeslot is on hold
	private final List<Logs> logs = new ArrayList<>();

	// ---------- Bookings ----------

	public void save(Booking booking) {
		bookings.add(Objects.requireNonNull(booking, "Booking is required."));
	}

	public Booking findById(int bookingId) {
		for (Booking booking : bookings) {
			if (booking.getBookingId() == bookingId) {
				return booking;
			}
		}
		return null;
	}

	public List<Booking> findAll() {
		return List.copyOf(bookings);
	}

	// Active bookings in the same room at an overlapping time (ignoreBookingId lets a booking move without clashing with itself).
	public List<Booking> findConflicting(Timeslot timeslot, int ignoreBookingId) {
		List<Booking> result = new ArrayList<>();
		for (Booking booking : bookings) {
			if (booking.isBooked() && booking.getBookingId() != ignoreBookingId && booking.conflictsWith(timeslot)) {
				result.add(booking);
			}
		}
		return result;
	}

	// ---------- Held timeslots ----------

	public void hold(Booking cancelledOverride) {
		heldBookings.add(Objects.requireNonNull(cancelledOverride, "Booking is required."));
	}

	public boolean isHeld(Timeslot timeslot) {
		for (Booking held : heldBookings) {
			if (held.conflictsWith(timeslot)) {
				return true;
			}
		}
		return false;
	}

	// Returns the released booking, or null if its timeslot was not on hold.
	public Booking releaseHold(int bookingId) {
		for (Booking held : heldBookings) {
			if (held.getBookingId() == bookingId) {
				heldBookings.remove(held);
				return held;
			}
		}
		return null;
	}

	public void releaseHoldsConflicting(Timeslot timeslot) {
		heldBookings.removeIf(held -> held.conflictsWith(timeslot));
	}

	// ---------- Log ----------

	public void saveLog(Logs entry) {
		logs.add(Objects.requireNonNull(entry, "Log entry is required."));
	}

	public List<Logs> findAllLogs() {
		return List.copyOf(logs);
	}

}
