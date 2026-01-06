package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Image;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EnterpriseService {

    /**
     * Looks for an Enterprise in the database that matches with the id
     * @param id type long serial, used to identify a specific enterprise in the database
     * @return An Enterprise if it was found or an empty optional if not
     */
    Optional<Enterprise> findById(long id);

    /**
     * Creates an Enterprise with the given parameters
     *
     * @param name    type unique text, name of the company
     * @param mission type text, the mission of the company
     * @param values  type text, the values of the company
     * @param photo   type long serial, id of the photo related to the enterprise
     * @return returns an Enterprise
     */
    Optional<Enterprise> createEnterprise(String name, String mission, String values, Image photo);

    /**
     *
     * @param name type unique text,  name of the company
     * @return An Enterprise if it was found or an empty optional if not
     */
    Optional<Enterprise> findByName(String name);


    List<Enterprise> findAll(long size, long page);

    /**
     * Updates an Enterprise form the database with the given parameters
     * @param id type long serial, used to identify a specific enterprise in the database
     * @param mission type text, the mission of the company
     * @param values type text, the values of the company
     * @param photo
     * @return An Enterprise if it was found and updated or an empty optional if not.
     */
    Optional<Enterprise> updateEnterprise(long id, String name, String mission, String values, LocalDate creationDate, Image photo);


    /**
     * finds the number of enterprises in the database, specially used for pagination
     * @return the amount
     */
    long findEnterpriseAmount();
}