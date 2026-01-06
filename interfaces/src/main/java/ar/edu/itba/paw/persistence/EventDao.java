package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EventDao {

    /**
     * Creates a new event.
     *
     * @param room        the id of the room.
     * @param enterprise  the id of the enterprise the HR employee works at.
     * @param title       the title of the event.
     * @param description the description of the event.
     * @param timeFrom    the start time of the event.
     * @param timeTo      the end time of the event.
     * @return an Optional containing the created event if successful, or an empty Optional if not.
     */
    Optional<Event> create(Room room, Enterprise enterprise, String title, String description, LocalDateTime timeFrom, LocalDateTime timeTo);

    /**
     * Returns an optional Event by id
     * @param id
     * @return an Optional containing the Event, or an empty Optional if it wasn't found.
     */
    Optional<Event> findById(long id);

    /**
     * Check availability of a room in a certain time frame
     * @param roomId
     * @param timeFrom
     * @param timeTo
     * @return true if the room is available, false otherwise
     */
    boolean checkAvailability(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo);

    /**
     * Returns all events after the current time.
     * @param now the current time.
     * @param enterpriseId the id of the user's enterprise
     * @param size the pagination size
     * @return List of events with the given details
     */
    List<Event> findAll(long size, long offset, LocalDateTime now, long enterpriseId);

    /**
     * Returns the total size of all events after the current time.
     * @param now the current time.
     * @param enterpriseId the id of the enterprise
     */
    long findAllTotalSize(LocalDateTime now, long enterpriseId);

    /**
     * Returns all events in the enterprise, with a boolean if the user attends or not.
     *
     * @param user the user to get events for.
     * @param size the pagination size
     * @param page the pagination offset
     * @param now  the current time.
     * @return List of events with the given details
     */
    List<EventParticipant> findAllByAttendingUser(User user, long size, long page, LocalDateTime now);

    /**
     * Returns the total size of all events after the current time.
     * @param now the current time.
     * @param user the user to get events for.
     * @return the total size of all events by user attending after the current time.
     */
    long findAllByAttendingUserTotalSize(LocalDateTime now, User user);

    /**
     * Returns more recent 5 upcoming events.
     *
     * @param now  the current time.
     * @param user the user to get events for.
     */
    List<Event> getUpcoming(LocalDateTime now, User user);

    /**
     * Returns total size of homonim method.
     * @param user the user to get events for.
     * @param now the current time.
     */
    long findAllByUserTotalSize(User user, LocalDateTime now);

    /**
     * Returns a List of Event posterior to current time.
     *
     * @param user the user to get events for.
     * @param size the number of events to return.
     * @param page the offset to start from.
     * @param now  the current time.
     */
    List<Event> findAllByUser(User user, long size, long page, LocalDateTime now);

    Optional<EventParticipant> findEventParticipant(long eventId, long userId);
}
