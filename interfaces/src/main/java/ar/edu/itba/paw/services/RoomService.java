package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Room;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface RoomService {

    /**
     * Creates a new room
     * @param enterprise
     * @param building
     * @param name
     * @param floor
     * @param capacity
     * @return a new Room object
     */
    Room create(long enterprise, String building, String name, long floor, long capacity, List<Long> selectedAmenities);

    /**
     * Deletes a room by its id
     * @param id
     */
    void delete (final long id);

    /**
     * Find a room by its id
     * @param id
     * @return an Optional containing the Room, or an empty Optional if wasn´t found.
     */
    Optional<Room> findByID(long id);

    /**
     * Find a room by its name
     * @param name
     * @return an Optional containing the Room, or an empty Optional if wasn´t found.
     */
    Optional<Room> findByName(String name);

    /**
     * Find all rooms of an enterprise id
     * @param enterpriseId
     * @param size
     * @param page
     * @return List of Rooms of a given enterprise id
     */
    List<Room> findAll(long enterpriseId, long size, long page);

    /**
     * Find all floors of a enterprise id
     * @param enterpriseId
     * @return List of floors
     */
    List<String> findAllFloors(long enterpriseId);

    /**
     * Find all roomnames of an enterprise id
     * @param enterpriseId
     * @return List of room names of an enterprise
     */
    List<String> findAllRoomNames(long enterpriseId);

    /**
     * Find all buildings of a id
     * @param id
     * @return List of buildings
     */
    List<String> findAllBuildings(long id);

    /**
     * Returns filtered available rooms
     * @param enterpriseId the id of the enterprise
     * @param building the building to filter
     * @param From the start time of the reservation
     * @param To the end time of the reservation
     * @param amenities the list of amenities to filter
     * @param size the number of rooms to return
     * @param page the page to start from
     * @return filtered available rooms
     */
    List<Room> findAvailableRooms(long enterpriseId, String building, LocalDateTime From, LocalDateTime To, List<Long> amenities, long size, long page);

    /**
     * Returns total size of filtered available rooms
     *
     * @param enterpriseId the id of the enterprise
     * @param building      the building to filter
     * @param From          the start time of the reservation
     * @param To            the end time of the reservation
     * @param amenities     the list of amenities to filter
     * @return the total size of the filtered available rooms
     */
    long findAvailableRoomsTotalSize(long enterpriseId, String building, LocalDateTime From, LocalDateTime To, List<Long> amenities);

    /**
     * Checks if a Room matches the given information
     * @param enterpriseId
     * @param building
     * @param name
     * @param floor
     * @return an Optional containing the Room, or an empty Optional if wasn´t found.
     */
    Optional<Room> roomMatches(long enterpriseId, String building, String name, int floor);


    /**
     * Get amount of rooms by enterprise id
     * @param enterpriseId
     * @return amount of rooms by enterprise id
     */
    long getRoomsByEnterpriseAmount(long enterpriseId);

    /**
     * Returns the rooms of an enterprise
     * @param enterpriseId the id of the enterprise
     * @return the rooms of an enterprise
     */
    List<Room> findRooms(long enterpriseId);
}
