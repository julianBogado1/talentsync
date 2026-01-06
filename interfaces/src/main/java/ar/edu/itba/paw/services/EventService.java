package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Event;
import ar.edu.itba.paw.models.EventParticipant;
import ar.edu.itba.paw.models.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EventService {
    /**
     * joins a user to an event
     *
     * @param eventId
     * @param userId
     * @return if it went right or not
     */
    int join(long eventId, long userId);

    /**
     * Removes user from event
     *
     * @param eventId the id of the event.
     * @param userId  the user to remove from the event.
     * @return if it went right or not
     */
    int leave(long eventId, long userId);

    /**
     * Creates a new event.
     * @param roomId the id of the room.
     * @param enterpriseId the id of the enterprise the HR employee works at.
     * @param title the title of the event.
     * @param description the description of the event.
     * @param timeFrom the start time of the event.
     * @param timeTo the end time of the event.
     * @return an Optional containing the created event if successful, or an empty Optional if not.
     */
    Optional<Event> create(long roomId, long enterpriseId, String title, String description, LocalDateTime timeFrom, LocalDateTime timeTo);

    /**
     * Returns an optional Event by id
     * @param id
     * @return an Optional containing the Event, or an empty Optional if it wasn't found.
     */
    Optional<Event> findById(long id);

    /**
     * Creates a new event.
     * @param size the number of events to return.
     * @param offset the offset to start from.
     * @param enterpriseId the id of the enterprise the employee works at.
     * @return a list of the enterprise events inside the time range.
     */
    List<Event> findAll(long size, long offset, long enterpriseId);

    /**
     * Creates a new event.
     * @param enterpriseId the id of the enterprise the employee works at.
     * @return count of the enterprise events inside the time range.
     */
    long findAllTotalSize(long enterpriseId);

    /**
     * Returns all events in the enterprise, with a boolean if the user attends or not.
     * @param user the user to get events for.
     * @param size the pagination size
     * @param page the pagination offset
     * @return List of events with the given details
     */
    List<EventParticipant> findAllByAttendingUser(User user, int size, int page);

    /**
     * Returns the total size of all events after the current time.
     * @param user the user to get events for.
     * @return the total size of all events by user attending after the current time.
     */
    long findAllByAttendingUserTotalSize(User user);

    /**
     * Check availability of a room in a certain time frame
     * @param roomId
     * @param timeFrom
     * @param timeTo
     * @return true if the room is available, false otherwise
     */
    boolean checkAvailability(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo);

    /**
     * Returns more recent 5 upcoming events.
     *
     * @param user the user to get events for.
     */
    List<Event> getUpcoming(User user);

    /**
     * Returns total size of homonim method.
     * @param user the user to get events for.
     */
    long findAllByUserTotalSize(User user);

    /**
     * Returns a List of Event posterior to current time.
     *
     * @param user the user to get events for.
     * @param size the number of events to return.
     * @param page the offset to start from.
     */
    List<Event> findAllByUser(User user, long size, long page);

}
