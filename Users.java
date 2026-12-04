

public final class Users {
	public final int userId;
	public final String userName;
	public final UserRole userRole;
	public enum UserRole {
		STUDENT,
		STAFF,
		BOOKING_AGENT
	};

	
	public Users(int userId, UserRole userRole, String userName) {
//		if (userId == null || userId.isBlank()) {
//			throw new IllegalArgumentException("User ID is required.");
//		}
//		if (userRole == null || userRole.isBlank()) {
//			throw new IllegalArgumentException("User role is required.");
//		}
//		if (user_name == null || user_name.isBlank()) {
//			throw new IllegalArgumentException("User name is required.");
//		}
		this.userId = userId;
		this.userRole = userRole;
		this.userName = userName;
	}
	
	public int getUserId() {
		return userId;
	}
	public UserRole getUserRole() {
		return userRole;
	}
	public String getUserName() {
		return userName;
	}
	
	
	
	public boolean isStudent() {
		return userRole == UserRole.STUDENT;
	}
	public boolean isStaff() {
		return userRole == UserRole.STAFF;
	}
	public boolean isBookingAgent() {
		return userRole == UserRole.BOOKING_AGENT;
	}
	
//	@Override
//	public String toString() {
//		
//	}
	
	
	
	

}







