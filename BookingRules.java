



public final class BookingRules {
	public final Users.UserRole userRole;
	public final boolean canOverride;
	public final boolean canActForOthers;
	
	public static final BookingRules[] RULES = {
			new BookingRules(Users.UserRole.STUDENT,false,false),
			new BookingRules(Users.UserRole.STAFF,true,false),
			new BookingRules(Users.UserRole.BOOKING_AGENT,true,true)
	};
	public BookingRules(Users.UserRole userRole, boolean mayOverride, boolean mayActForOthers) {
		this.userRole = userRole;
		this.canOverride = canOverride;
		this.canActForOthers = canActForOthers;
	}
	public static BookingRules perUser(Users user) {
		for (BookingRules rule : RULES) {
			if (rule.rules(user.getUserRole())) {
				return rule;
			}
		}	
	}
	
	public boolean rules(Users.UserRole otherUserRole) {
		boolean sameUser = userRole.equals(otherUserRole);
		return sameUser;
	}
	
	public boolean canOverride() {
		return canOverride;
	}
	public boolean bookForOthers(Users user, Users otherUser) {
		boolean canBook = user.equals(otherUser);
		if (canActForOthers) {
			canBook = !(otherUser.isBookingAgent());
		}
		return canBook;
		
	}
	
	
	
	
	
	
	
	
	
	
	

}









