package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.VerificationToken;
import ar.edu.itba.paw.persistence.VerificationTokenDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Transactional
@Service
public class VerificationTokenServiceImpl implements VerificationTokenService{

    private final VerificationTokenDao verificationTokenDao;

    @Autowired
    public VerificationTokenServiceImpl(VerificationTokenDao verificationTokenDao) {
        this.verificationTokenDao = verificationTokenDao;
    }

    @Override
    public Optional<VerificationToken> createToken(String token, long userId, long enterpriseId) {
        return verificationTokenDao.createToken(token, userId, enterpriseId);
    }

    @Override
    public void deleteVerificationTokenByToken( String token) {
        verificationTokenDao.deleteVerificationTokenByToken(token);
    }


    @Override
    @Transactional(readOnly = true)
    public Optional<VerificationToken> findByToken(String token) {
        return verificationTokenDao.findByToken(token);
    }

    @Deprecated
    @Override
    @Transactional(readOnly = true)
    public Optional<VerificationToken> findByUser(long userId) {
        return verificationTokenDao.findByUser(userId);
    }
}
