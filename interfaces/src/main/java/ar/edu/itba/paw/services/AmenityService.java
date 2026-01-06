package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Amenity;

import java.util.List;
import java.util.Optional;

public interface AmenityService {

    /**
     * Creates an amenity.
     *
     * @param name       the name of the amenity.
     * @param enterpriseId the enterprise of the amenity.
     * @return an Amenity object containing the new amenity.
     */
    Amenity createAmenity(String name, long enterpriseId);

    /**
     * Returns a list of the amenities of a enterprise
     * @param enterpriseId    the enterprise
     * @return a list of Amenity
     */
    List<Amenity> findByEnterprise(long enterpriseId);

    /**
     * Process amenities with its corresponding room
     * @param roomId
     * @param amenities list of all amenities
     */
    void processAmenities(long roomId, List<Long> amenities);

    /**
     * Creates an empty list of amenities.
     * @return a list of Longs representing the ids of the amenities.
     */
    List<Long> createEmptyAmenityList();

    /**
     * Finds the number of amenities that an enterprise has.
     * @param enterpriseId the enterprise id number
     * @return the number of amenities
     */
    int findByEnterpriseTotalSize(long enterpriseId);
}
