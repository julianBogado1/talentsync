package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Reservation;
import ar.edu.itba.paw.models.ReservationUserRoom;
import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.models.RoomReservation;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationDao {

    /**
     * Creates a new Reservation
     * @param roomId
     * @param userId
     * @param timeFrom
     * @param timeTo
     * @return a new Reservation object with the Reservation information
     */
    Reservation create(long roomId, long userId, LocalDateTime timeFrom, LocalDateTime timeTo);

    /**
     * Finds all the reservations of a given user
     * @param userId
     * @param size
     * @param page
     * @return List of Reservation
     */
    List<Reservation> findByUser(long userId, int size, int page);

    /**
     * Checks if the room is available for a reservation
     *
     * @param roomId
     * @param timeFrom
     * @param timeTo
     * @return true if available, false otherwise
     */
    boolean checkReservation(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo);

    /**
     * Deletes a Reservation
     * @param id
     */
    void delete(final long id);

    /**
     * Returns reservations made by user
     * @param userId type long int, represents user id to which the vacation request belongs
     * @param size type long int, represents the number of reservations to be returned
     * @param page type long int, represents the page number to be returned
     * @param now type LocalDateTime, represents the current date and time
     * @return a list of RoomReservation objects containing reservation, user and room information.
     */
    List<RoomReservation> reservationsByUserId(long userId, long size, long page, LocalDateTime now);

    /**
     * Returns the total number of reservations made by user
     * @param userId type long int, represents user id to which the vacation request belongs
     * @param now type LocalDateTime, represents the current date and time
     * @return the total number of reservations made by user
     */
    long reservationsByUserIdTotalSize(long userId, LocalDateTime now);

    /**
     * Function that searches for the most reservations in a weekday for a given enterprise
     * @param enterpriseId
     * @return A list of the number of rooms reserved, each element of the list represents a day of the week.
     */
    public long[]  findMostReservationsInTheWeek( long enterpriseId );

    /**
     * Function that searches for the most reservations in a weekday for a given enterprise and returns the rooms
     * @param enterpriseId
     * @return A list of the most reserved room, each element of the list represents a day of the week.
     */
    public List<Room> findMostReservedRoomForWeekDay(long enterpriseId );
}
