


public final class StudyRoom {
	private final int roomId;
	private final int buildingId;
	private boolean status; // boolean ??
	

	
	public StudyRoom(int roomId, int buildingId, boolean status) {
		this.roomId = roomId;
		this.buildingId = buildingId;
		this.status = status;
	}
	
	
	
	
	public boolean isAvailable() {
		return status;
	}
	public int getRoomId() {
		return roomId;
	}
	public int getBuildingId() {
		return buildingId;
	}
	
	
}