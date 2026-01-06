package ar.edu.itba.paw.services;

import ar.edu.itba.paw.models.*;
import ar.edu.itba.paw.persistence.EventDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Transactional
@Service
public class EventServiceImpl implements EventService {

    private final EventDao eventDao;
    private final EmailService es;
    private final UserService us;
    private final RoomService rs;
    private final EnterpriseService ents;

    @Autowired
    public EventServiceImpl(final EventDao eventDao, final EmailService es, UserService us, RoomService rs, EnterpriseService ents) {
        this.eventDao = eventDao;
        this.es = es;
        this.us = us;
        this.rs = rs;
        this.ents = ents;
    }

    @Override
    @Transactional
    public int join(long eventId, long userId) {
        Event event = eventDao.findById(eventId).orElseThrow(() -> new IllegalArgumentException("Event not found"));
        User user = us.findById(userId).orElseThrow(()->new IllegalArgumentException("User not found"));

        Optional<EventParticipant> existingParticipantOpt = eventDao.findEventParticipant(eventId, userId);

        if (existingParticipantOpt.isPresent()) {
            EventParticipant participant = existingParticipantOpt.get();
            if (!participant.isAttending()) {
                participant.setAttending(true);
                es.eventInteractionEmail(Locale.forLanguageTag(user.getLanguageTag()), "joinEvent", user.getUsername(), user.getUserEmail(), event.getTitle(), event.getDescription(), event.getTimeFrom(), event.getTimeTo(), event.getRoom().getName(), event.getRoom().getBuilding(), event.getRoom().getFloor());
                return 1;
            } else {
                return 0;
            }
        } else {
            EventParticipant newParticipant = new EventParticipant(event, user, true);
            event.getEventParticipants().add(newParticipant);
            user.getEventsAttending().add(newParticipant);
            es.eventInteractionEmail(Locale.forLanguageTag(user.getLanguageTag()), "joinEvent", user.getUsername(), user.getUserEmail(), event.getTitle(), event.getDescription(), event.getTimeFrom(), event.getTimeTo(), event.getRoom().getName(), event.getRoom().getBuilding(), event.getRoom().getFloor());
            return 1;
        }

    }

    @Override
    @Transactional
    public int leave(long eventId, long userId){
        Event event = eventDao.findById(eventId).orElseThrow(() -> new IllegalArgumentException("Event not found"));
        User user = us.findById(userId).orElseThrow(()->new IllegalArgumentException("User not found"));

        Optional<EventParticipant> existingParticipantOpt = eventDao.findEventParticipant(eventId, userId);

        if (existingParticipantOpt.isPresent()) {
            EventParticipant participant = existingParticipantOpt.get();
            if (participant.isAttending()) {
                participant.setAttending(false);
                es.eventInteractionEmail(Locale.forLanguageTag(user.getLanguageTag()), "leaveEvent", user.getUsername(), user.getUserEmail(), event.getTitle(), event.getDescription(), event.getTimeFrom(), event.getTimeTo(), event.getRoom().getName(), event.getRoom().getBuilding(), event.getRoom().getFloor() );
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }

//        List<EventParticipant> eventParticipantList = event.getEventParticipants();
//        List<EventParticipant> eventsAttendingList = user.getEventsAttending();
//        EventParticipant eventParticipant = new EventParticipant(event, user, true);
//
//        if(!eventParticipantList.contains(eventParticipant) && !eventsAttendingList.contains(eventParticipant)){
//            return 0;
//        }
//
//        event.getEventParticipants().remove(eventParticipant);
//        user.getEventsAttending().remove(eventParticipant);
//        es.eventInteractionEmail(Locale.forLanguageTag(user.getLanguageTag()), "leaveEvent", user.getUsername(), user.getUserEmail(), event.getTitle(), event.getDescription(), event.getTimeFrom(), event.getTimeTo(), event.getRoom().getName(), event.getRoom().getBuilding(), event.getRoom().getFloor() );
//        return 1;
    }

    @Override
    public Optional<Event> create(long roomId, long enterpriseId, String title, String description, LocalDateTime timeFrom, LocalDateTime timeTo){
        Room room = rs.findByID(roomId).orElseThrow(()->new IllegalArgumentException("Room not found"));
        Enterprise enterprise = ents.findById(enterpriseId).orElseThrow(()->new IllegalArgumentException("Enterprise not found"));
        return eventDao.create(room, enterprise, title, description, timeFrom, timeTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Event> findById(long id) {
        return eventDao.findById(id);
    }


    @Override
    @Transactional(readOnly = true)
    public boolean checkAvailability(long roomId, LocalDateTime timeFrom, LocalDateTime timeTo) {
        return eventDao.checkAvailability(roomId, timeFrom, timeTo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> getUpcoming(User user) {
        return eventDao.getUpcoming(LocalDateTime.now(), user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAll(long size, long offset, long enterpriseId) {
        return eventDao.findAll(size, offset, LocalDateTime.now(), enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public long findAllTotalSize(long enterpriseId) {
        return eventDao.findAllTotalSize(LocalDateTime.now(), enterpriseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventParticipant> findAllByAttendingUser(User user, int size, int page) {
        return eventDao.findAllByAttendingUser(user, size, page, LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public long findAllByAttendingUserTotalSize(User user) {
        return eventDao.findAllByAttendingUserTotalSize(LocalDateTime.now(), user);
    }

    @Override
    @Transactional(readOnly = true)
    public long findAllByUserTotalSize(User user) {
        return eventDao.findAllByUserTotalSize(user, LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAllByUser(User user, long size, long page) {
        return eventDao.findAllByUser(user, size, page, LocalDateTime.now());
    }
}
