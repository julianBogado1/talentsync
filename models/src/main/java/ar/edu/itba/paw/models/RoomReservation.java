package ar.edu.itba.paw.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class RoomReservation {
    private long id;
    private String building;
    private String name;
    private long floor;
    private long capacity;
    private LocalDateTime timeFrom;
    private LocalDateTime timeTo;

    /* */ RoomReservation(){
        // empty for hibernate
    }

    public RoomReservation(final String building, String name, long floor, long capacity, LocalDateTime timeFrom, LocalDateTime timeTo, Long id){
        this.id = id;
        this.building = building;
        this.name = name;
        this.floor = floor;
        this.capacity = capacity;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }
    public long getId() {return id;}
    public String getBuilding() {return building;}
    public String getName() {return name;}
    public long getFloor() {return floor;}
    public long getCapacity() {return capacity;}
    public LocalDateTime getTimeFrom() {return timeFrom;}
    public LocalDateTime getTimeTo() {return timeTo;}
    public Date getTimeFromDate() {
        return Date.from(timeFrom.atZone(ZoneId.systemDefault()).toInstant());
    }

    public void setId(long id) {this.id = id;}
    public void setBuilding(String building) {this.building = building;}
    public void setName(String name) {this.name = name;}
    public void setFloor(long floor) {this.floor = floor;}
    public void setCapacity(long capacity) {this.capacity = capacity;}
    public void setTimeFrom(LocalDateTime timeFrom) {this.timeFrom = timeFrom;}
    public void setTimeTo(LocalDateTime timeTo) {this.timeTo = timeTo;}

    public Date getTimeToDate() {
        return Date.from(timeTo.atZone(ZoneId.systemDefault()).toInstant());
    }
    public String getInterval() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);

        LocalDate dateOfEvent = timeFrom.toLocalDate();

        String datePrefix;
        if (dateOfEvent.isEqual(today)) {
            datePrefix = "Today, ";
        } else if (dateOfEvent.isEqual(tomorrow)) {
            datePrefix = "Tomorrow, ";
        } else {
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMM d");
            datePrefix = dateOfEvent.format(dateFormatter) + ", ";
        }

        String timeInterval = timeFrom.format(timeFormatter) + " - " + timeTo.format(timeFormatter);
        return datePrefix + timeInterval;
    }




}
