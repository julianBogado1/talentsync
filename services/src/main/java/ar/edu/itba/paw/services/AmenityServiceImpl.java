package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Amenity;
import ar.edu.itba.paw.models.Enterprise;
import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.persistence.AmenityDao;
import ar.edu.itba.paw.persistence.EnterpriseDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class AmenityServiceImpl implements AmenityService{
    private final AmenityDao amenityDao;
    private final EnterpriseService es;
    private final RoomService rs;

    @Autowired
    public AmenityServiceImpl(final AmenityDao amenityDao, final EnterpriseService es, RoomService rs) {
        this.amenityDao = amenityDao;
        this.es = es;
        this. rs = rs;
    }

    @Override
    public Amenity createAmenity(String name, long enterpriseId) {
        return amenityDao.createAmenity(name, es.findById(enterpriseId).get());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Amenity> findByEnterprise(long enterpriseId) {
        return amenityDao.findByEnterprise(es.findById(enterpriseId).get());
    }

    @Override
    @Transactional(readOnly = true)
    public void processAmenities(long roomId, List<Long> amenities) {
        amenityDao.processAmenities(rs.findByID(roomId).get(),amenities);
    }

    @Override
    public List<Long> createEmptyAmenityList() {
        return new ArrayList<>();
    }
    @Override
    public int findByEnterpriseTotalSize(long enterpriseId){
        return amenityDao.findByEnterpriseTotalSize(enterpriseId);
    }


}
