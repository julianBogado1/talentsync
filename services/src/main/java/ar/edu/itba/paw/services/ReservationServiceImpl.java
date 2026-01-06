package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.Reservation;
import ar.edu.itba.paw.models.ReservationUserRoom;
import ar.edu.itba.paw.models.Room;
import ar.edu.itba.paw.models.RoomReservation;
import ar.edu.itba.paw.persistence.ReservationDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
@Transactional
@Service
public class ReservationServiceImpl implements ReservationService {
    private ReservationDao reservationDao;

    @Autowired
    public ReservationServiceImpl(final ReservationDao reservationDao){
        this.reservationDao=reservationDao;
    }

    @Override
    public Reservation create(long roomId, long userId, LocalDateTime timeFrom, LocalDateTime timeTo) {
        return reservationDao.create(roomId, userId, timeFrom, timeTo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findByUser(long userId, int size, int page) {
        return reservationDao.findByUser(userId, size, page);
    }

    @Override
    @Transactional(readOnly = true)
    public Boolean checkReservation(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo) {
        return reservationDao.checkReservation(roomId, timeFrom, timeTo);
    }

    @Override
    public void delete(long id) {
        reservationDao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomReservation> reservationsByUserId(long userId, long size, long page) {

        return reservationDao.reservationsByUserId(userId, size, page, LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public long reservationsByUserIdTotalSize(long userId){
        return reservationDao.reservationsByUserIdTotalSize(userId, LocalDateTime.now());
    }

    @Override
    public String getPreviousParams(String fullUrl){
        String choppedUrl = fullUrl.contains("?") ? fullUrl.substring(0, fullUrl.indexOf("?")) : fullUrl;
        return choppedUrl.replaceAll("(&reservedRooms(Page|Size)=.*)", "");
    }

    @Override
    public long[] findMostReservationsInTheWeek(long enterpriseId) {
        return reservationDao.findMostReservationsInTheWeek(enterpriseId);
    }

    @Override
    public  List<Room>  findMostReservedRoomForWeekDay(long enterpriseId) {
        return reservationDao.findMostReservedRoomForWeekDay(enterpriseId);
    }
}
