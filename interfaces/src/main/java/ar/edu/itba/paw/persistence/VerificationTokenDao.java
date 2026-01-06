package ar.edu.itba.paw.persistence;

import ar.edu.itba.paw.models.VerificationToken;

import java.util.Optional;

public interface VerificationTokenDao {

    /**
     * Returns a new verification token object
     * @param token type string, represents the actual token
     * @param userId type long, represents the user to which the token belongs
     * @return Optional of VerificationToken, the new token object or empty
     */
    Optional<VerificationToken> createToken(String token, long userId, long enterpriseId);

    /**
     * Returns a token based on the actual token
     * @param token type String, represents the token itself
     * @return Optional of VerificationToken, the verification token object with the corresponding token or empty
     */

    Optional<VerificationToken> findByToken(String token);

    /**
     * Returns a token based on the actual token
     * @param userId type long int, represents the user id to whom the verification token belongs
     * @return Optional of VerificationToken, the verification token object with the corresponding token or empty
     */
    @Deprecated
    Optional<VerificationToken> findByUser(long userId);

    /**
     * Deletes a verification token row from the database based on the token
     * @param token type string, represents actual token
     */
    void deleteVerificationTokenByToken(String token);
}
