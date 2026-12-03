import java.time.LocalDateTime;
import java.util.Objects;

public final class Timeslot {
	private final int timeslotId; //Timeslot timeslot ??
	private int roomId;
//	private final String building_id;
//	private boolean status;
	private LocalDateTime startDate;
	private LocalDateTime endDate;
	
	
	
	
	public Timeslot(int timeslotId, int roomId, boolean status, LocalDateTime startDate, LocalDateTime endDate) {
		this.timeslotId = timeslotId;
		this.roomId = roomId;
		this.startDate = Objects.requireNonNull(startDate,"Start time is required.");
		this.endDate = Objects.requireNonNull(endDate,"End time is required.");
		
		if(!endDate.isAfter(startDate)) {
			throw new IllegalArgumentException("End time must be after start time.");
		}
	}
	public boolean checkOverlap(Timeslot otherTimeslot) {
		Objects.requireNonNull(otherTimeslot,"Other period is required.");
		return startDate.isBefore(otherTimeslot.endDate) && otherTimeslot.startDate.isBefore(endDate);
	}

	
	
	
//	public boolean isAvailable() {
//		return status;
//	}
	public int getTimeslot() {
		return timeslotId;
	}
	public int getRoomId() {
		return roomId;
	}
//	public String getBuildingId() {
//		return building_id;
//	}
	public LocalDateTime getStartDate() {
		return startDate;
	}
	public LocalDateTime getEndDate() {
		return endDate;
	}

	
//	@Override
//	public String toString() {
//		
//	}
	

}







