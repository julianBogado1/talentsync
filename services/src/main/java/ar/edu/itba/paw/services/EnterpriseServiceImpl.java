package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Image;
import ar.edu.itba.paw.persistence.EnterpriseDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class EnterpriseServiceImpl implements EnterpriseService {

    private final EnterpriseDao enterpriseDao;
    private final Logger LOGGER = LoggerFactory.getLogger(EnterpriseServiceImpl.class);

    @Autowired
    public EnterpriseServiceImpl(final EnterpriseDao enterpriseDao) {
        this.enterpriseDao = enterpriseDao;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Enterprise> findById(long id) {
        return enterpriseDao.findById(id);
    }

    @Override
    public Optional<Enterprise> createEnterprise(String name, String mission, String values, Image photo) {
        return enterpriseDao.create(name, mission, values, photo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Enterprise> findByName(String name) {
        return enterpriseDao.findByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enterprise> findAll(long size, long page) {
        return enterpriseDao.findAll(size, page);
    }

    @Override
    public Optional<Enterprise> updateEnterprise(long id, String name, String mission, String values, LocalDate creationDate, Image photo) {
        Enterprise updateEnterprise = new Enterprise(id, name, mission, values, photo, creationDate);
        Optional<Enterprise> maybeEnterprise = enterpriseDao.findById(updateEnterprise.getId());
        Enterprise enterprise = maybeEnterprise.orElse(null);
        if (enterprise == null) {
            LOGGER.error("Enterprise not found");
            return Optional.empty();
        }
        Optional.ofNullable(updateEnterprise.getName()).ifPresent(enterprise::setName);
        Optional.ofNullable(updateEnterprise.getMission()).ifPresent(enterprise::setMission);
        Optional.ofNullable(updateEnterprise.getValues()).ifPresent(enterprise::setValues);
        Optional.ofNullable(updateEnterprise.getPhoto()).ifPresent(enterprise::setPhoto);
        return Optional.of(enterprise);
    }

    @Override
    @Transactional(readOnly = true)
    public long findEnterpriseAmount(){
        return enterpriseDao.findEnterprisesAmount();
    }
}
