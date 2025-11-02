package com.evnt.mgmt.service;

import com.evnt.mgmt.entity.Event;
import com.evnt.mgmt.entity.RSVP;
import com.evnt.mgmt.entity.User;
import com.evnt.mgmt.repository.EventRepository;
import com.evnt.mgmt.repository.RSVPRepository;
import com.evnt.mgmt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RSVPService {

    @Autowired
    private RSVPRepository rsvpRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    public String joinEvent(Long eventId, String userEmail) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        Optional<User> userOpt = userRepository.findByEmail(userEmail);

        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "Event or user not found";
        }

        User user = userOpt.get();
        Event event = eventOpt.get();

        if (rsvpRepository.existsByUserAndEvent(user, event)) {
            return "Already joined this event";
        }

        RSVP rsvp = RSVP.builder()
                .user(user)
                .event(event)
                .build();

        rsvpRepository.save(rsvp);
        return "Joined successfully";
    }

    public String leaveEvent(Long eventId, String userEmail) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        Optional<User> userOpt = userRepository.findByEmail(userEmail);

        if (eventOpt.isEmpty() || userOpt.isEmpty()) {
            return "Event or user not found";
        }

        Optional<RSVP> rsvpOpt = rsvpRepository.findByUserAndEvent(userOpt.get(), eventOpt.get());
        if (rsvpOpt.isEmpty()) {
            return "You have not joined this event";
        }

        rsvpRepository.delete(rsvpOpt.get());
        return "Left event successfully";
    }

    public long getEventAttendeeCount(Long eventId) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        if (eventOpt.isEmpty()) return 0;
        return rsvpRepository.countByEvent(eventOpt.get());
    }
}