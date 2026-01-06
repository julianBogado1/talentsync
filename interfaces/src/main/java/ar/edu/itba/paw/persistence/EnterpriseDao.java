package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Image;

import java.util.List;
import java.util.Optional;

public interface EnterpriseDao {
    /**
     * Creates an Enterprise with the given parameters
     *
     * @param name    type unique text, name of the company
     * @param mission type text, the mission of the company
     * @param values  type text, the values of the company
     * @param photo   type long serial, id of the photo related to the enterprise
     * @return returns an Enterprise
     */
    Optional<Enterprise> create(String name, String mission, String values, Image photo);

    /**
     * Looks for an Enterprise in the database that matches with the id
     * @param id type long serial, used to identify a specific enterprise in the database
     * @return An Enterprise if it was found or an empty optional if not
     */
    Optional<Enterprise> findById(long id);

    /**
     *
     * @param name type unique text,  name of the company
     * @return An Enterprise if it was found or an empty optional if not
     */
    Optional<Enterprise> findByName(String name);

    /**
     * Searches all the enterprises in the database
     * @return A list of enterprises
     */
    List<Enterprise> findAll(long size, long page);

    /**
     * finds the number of enterprises in the database, specially used for pagination
     * @return the amount
     */
    long findEnterprisesAmount();

}
