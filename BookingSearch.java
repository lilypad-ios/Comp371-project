import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.List;
import java.util.Objects;


public final class BookingSearch {
	public final BookingRepository bookingRepository;
	public final RoomAvailability roomAvailability;
	public final LocalDate today;
	
	public BookingSearch(BookingRepository bookingRepository, RoomAvailability roomAvailability, LocalDate today) {
		this.bookingRepository = bookingRepository;
		this.roomAvailability = roomAvailability;
		this.today = today;
	}
	
	
	public List<SearchResult> searchByRoom(int userId, String roomCode, LocalDate date) {
		StudyRoom studyRoom = StudyRoom.findStudyRooms(roomCode);
		if (studyRoom == null) {
			return List.of();
		}
		return searchStudyRooms(userId, List.of(studyRoom), date);
	}
	
	
	public List<SearchResult> searchByBuilding(int userId, char buildingId, LocalDate date) {
		return searchStudyRooms(userId, StudyRoom.getRoomsInBuilding(building), date);
	}
	
	
	public List<SearchResult> searchByTimeslot(int userId, LocalDateTime startDate, LocalDateTime endDate) {
		                     
	}
	
	
	public final class SearchResult {
		public final StudyRoom studyRoom;
		public final Timeslot timeslot;
		public TimeslotStatus timeslotStatus;
		public enum TimeslotStatus {
			AVAILABLE,
			STUDENT_BOOKING,
			STAFF_BOOKING,
			TEMP_HOLD
		};
		
		public SearchResult(StudyRoom studyRoom, Timeslot timeslot, TimeslotStatus timeslotStatus) {
			this.studyRoom = studyRoom;
			this.timeslot = timeslot;
			this.timeslotStatus = timeslotStatus;
		}
		public StudyRoom getStudyRoom() {
			return studyRoom;
		}
		public Timeslot getTimeslot() {
			return timeslot;
		}
		public TimeslotStatus getTimeslotStatus() {
			return timeslotStatus;
		}
		
		
//		@Override
//		public String toString() {
//			
//		}
		
	}

}





