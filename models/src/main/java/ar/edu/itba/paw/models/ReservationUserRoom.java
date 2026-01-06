package ar.edu.itba.paw.models;

public class ReservationUserRoom {
    private final long reservationId;
    private final long roomId;
    private final long userId;
    private final String timeFrom;
    private final String timeTo;
    private final String building;
    private final String roomName;
    private final long floor;
    private final long capacity;
    private final String userEmail;
    private final String username;

    public ReservationUserRoom(final long reservationId, long roomId, long userId, String timeFrom, String timeTo,
                               String building, String roomName, long floor, long capacity, String userEmail, String username) {
        this.reservationId = reservationId;
        this.roomId = roomId;
        this.userId = userId;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
        this.building = building;
        this.roomName = roomName;
        this.floor = floor;
        this.capacity = capacity;
        this.userEmail = userEmail;
        this.username = username;
    }
    public long getReservationId() {
        return reservationId;
    }
    public long getRoomId() {
        return roomId;
    }
    public long getUserId() {
        return userId;
    }
    public String getTimeFrom() {
        return timeFrom;
    }
    public String getTimeTo() {
        return timeTo;
    }
    public String getBuilding() {
        return building;
    }
    public String getRoomName() {
        return roomName;
    }
    public long getFloor() {
        return floor;
    }
    public long getCapacity() {
        return capacity;
    }
    public String getUserEmail() {
        return userEmail;
    }
    public String getUsername() {
        return username;
    }

}
