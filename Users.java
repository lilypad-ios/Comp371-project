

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
	
	
//	@Override
//	public String toString() {
//		
//	}
	
	
	
	

}







