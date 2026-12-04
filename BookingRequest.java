import java.time.LocalDateTime;
//import java.util.Objects;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;



public final class BookingRequest {
	public final int userId;
	public final String roomCode;
	public final LocalDateTime startDate;
	public final LocalDateTime endDate;
	
	
	public BookingRequest(Builder builder) {
		this.userId = builder.userId;
		this.roomCode = builder.roomCode;
		this.startDate = builder.startDate;
		this.endDate = builder.endDate;
	}
	
	public static final class Builder {
		public int userId;
		public String roomCode;
		public LocalDateTime startDate;
		public LocalDateTime endDate;
		
		public Builder userId(int userId) {
			this.userId = userId;
			return this;
		}
		public Builder roomCode(String roomCode) {
			this.roomCode = roomCode;
			return this;
		}
		public Builder startDate(LocalDateTime startDate) {
			this.startDate = startDate;
			return this;
		}
		public Builder endDate(LocalDateTime endDate) {
			this.endDate = endDate;
			return this;
		}
		
		public BookingRequest build() {
			return new BookingRequest(this);
		}
	}
	
	
	
	
	public int getUserId() {
		return userId;
	}
	public String getStudyRoom() {
		return roomCode;
	}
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











