import java.time.LocalDateTime;

//logs must be final
public final class Logs {
	private final int logEntryId;
	private final int bookingId;
	private final LocalDateTime logTimeStamp;
	private final Action action;
	private final int actionUserId;
	public enum Action {
		CREATE,
		EDIT,
		CANCEL,
		OVERRIDE,
		REPLACE //for booking agents
	};

	public Logs(int logEntryId, int bookingId, LocalDateTime logTimeStamp, Action action, int actionUserId) {
		this.logEntryId = logEntryId;
		this.bookingId = bookingId;
		this.logTimeStamp = LocalDateTime.now();
		this.action = action;
		this.actionUserId = actionUserId;
	}
	
//need null checks	
	public int getLogEntryId() {
		return logEntryId;
	}
	public int getBookingId() {
		return bookingId;
	}
	public LocalDateTime getTimeStamp() {
		return logTimeStamp;
	}
	public Action getAction() {
		return action;
	}
	public int getActionUserId() {
		return actionUserId;
	}
	
//	@Override
//	public String toString() {
//		
//	}

}












