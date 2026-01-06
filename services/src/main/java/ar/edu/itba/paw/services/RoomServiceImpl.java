package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.persistence.RoomDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class RoomServiceImpl implements RoomService{
    private final RoomDao roomdao;
    private final AmenityService as;

    @Autowired
    public RoomServiceImpl(final RoomDao roomdao,@Lazy AmenityService as){
        this.roomdao=roomdao;
        this.as = as;
    }

    @Override
    public Room create(long enterpriseId, String building, String name, long floor, long capacity, List<Long> selectedAmenities) {
        Room createdRoom = roomdao.create(enterpriseId, building, name, floor, capacity);
        if (selectedAmenities != null && !selectedAmenities.isEmpty()) {
            as.processAmenities(createdRoom.getId(),selectedAmenities);
        }
        return createdRoom;
    }

    @Override
    public void delete(long id) {
        roomdao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Room> findByID(long id) {
        return roomdao.findByID(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Room> findByName(String name) {
        return roomdao.findByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Room> findAll(long enterpriseId, long size, long page) {
        return roomdao.findAll(enterpriseId, size, page);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> findAllFloors(long enterpriseId) {
        return roomdao.findAllFloors(enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> findAllRoomNames(long enterpriseId) {
        return roomdao.findAllRoomNames(enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> findAllBuildings(long id) {
        return roomdao.findAllBuildings(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Room> findAvailableRooms(long enterpriseId, String building, LocalDateTime From, LocalDateTime To, List<Long> amenities, long size, long page){
        return roomdao.findAvailableRooms(enterpriseId, building,From,To, normalizeAmenities(amenities),size ,page );
    }
    @Override
    @Transactional(readOnly = true)
    public long findAvailableRoomsTotalSize(long enterpriseId, String building, LocalDateTime From, LocalDateTime To, List<Long> amenities){
        return roomdao.findAvailableRoomsTotalSize(enterpriseId, building,From,To,normalizeAmenities(amenities));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Room> roomMatches(long enterpriseId, String building, String name, int floor) {
        return roomdao.roomMatches(enterpriseId,building,name,floor);
    }

    @Override
    @Transactional(readOnly = true)
    public long getRoomsByEnterpriseAmount(long enterpriseId) {
        return roomdao.getRoomsByEnterpriseAmount(enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Room> findRooms(long enterpriseId) {
        return roomdao.findRooms(enterpriseId);
    }

    private List<Long> normalizeAmenities(List<Long> amenities){
        return amenities != null ? new ArrayList<>(new LinkedHashSet<>(amenities)) : null;
    }
}
