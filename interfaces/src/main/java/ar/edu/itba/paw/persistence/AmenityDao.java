package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Amenity;
import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Room;

import java.util.List;
import java.util.Optional;

public interface AmenityDao {

    /**
     * Creates an amenity.
     *
     * @param name       the name of the amenity.
     * @param enterprise the enterprise of the amenity.
     * @return an Amenity object containing the new amenity.
     */
    Amenity createAmenity(String name, Enterprise enterprise);

    /**
     * Returns a list of the amenities of a enterprise
     * @param enterprise    the enterprise
     * @return a list of Amenity
     */
    List<Amenity> findByEnterprise(Enterprise enterprise);

    /**
     * Process amenities with its corresponding room
     * @param room
     * @param amenities list of all amenities
     */
    void processAmenities(Room room, List<Long> amenities);

    /**
     * Finds the number of amenities that an enterprise has.
     * @param enterpriseId the enterprise id number
     * @return the number of amenities
     */
    int findByEnterpriseTotalSize(long enterpriseId);
}
