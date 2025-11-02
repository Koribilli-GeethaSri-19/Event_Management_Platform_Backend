package com.evnt.mgmt.service;

import com.evnt.mgmt.entity.Event;
import com.evnt.mgmt.entity.RSVP;
import com.evnt.mgmt.entity.User;
import com.evnt.mgmt.repository.EventRepository;
import com.evnt.mgmt.repository.RSVPRepository;
import com.evnt.mgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final RSVPRepository rsvpRepository;

    // ✅ Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // ✅ Get event by ID
    public Event getEvent(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    // ✅ Create event (creator is optional — admin or system can call without user)
    public Event createEvent(Event event, String creatorEmail) {
        if (creatorEmail != null && !creatorEmail.isEmpty()) {
            User user = userRepository.findByEmail(creatorEmail)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            event.setCreatedBy(user);
        }
        return eventRepository.save(event);
    }

    // ✅ Update event
    public Event updateEvent(Long id, Event newEvent) {
        Event existing = getEvent(id);
        existing.setTitle(newEvent.getTitle());
        existing.setDescription(newEvent.getDescription());
        existing.setLocation(newEvent.getLocation());
        existing.setCategory(newEvent.getCategory());
        existing.setDateTime(newEvent.getDateTime());
        existing.setCapacity(newEvent.getCapacity());
        return eventRepository.save(existing);
    }

    // ✅ Delete event
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    // ✅ Search events by keyword (title or description)
    public List<Event> searchEvents(String keyword) {
        if (keyword == null || keyword.isEmpty()) return eventRepository.findAll();
        return eventRepository.searchByKeyword(keyword);
    }

    // ✅ Filter by category
    public List<Event> filterByCategory(String category) {
        return eventRepository.findByCategoryIgnoreCase(category);
    }

    // ✅ Filter by location
    public List<Event> filterByLocation(String location) {
        return eventRepository.findByLocationContainingIgnoreCase(location);
    }

    // ✅ Filter by date range
    public List<Event> filterByDateRange(LocalDateTime start, LocalDateTime end) {
        return eventRepository.findByDateTimeBetween(start, end);
    }

//    // ✅ Join an event
//    public String joinEvent(Long eventId, String email) {
//        User user = userRepository.findByEmail(email).orElseThrow();
//        Event event = getEvent(eventId);
//
//        if (rsvpRepository.findByUserAndEvent(user, event).isPresent()) {
//            return "Already joined this event.";
//        }
//        if (rsvpRepository.countByEvent(event) >= event.getCapacity()) {
//            return "Event is full!";
//        }
//
//        RSVP rsvp = RSVP.builder().user(user).event(event).build();
//        rsvpRepository.save(rsvp);
//        return "Joined event successfully!";
//    }
//
//    // ✅ Leave event
//    public String leaveEvent(Long eventId, String email) {
//        User user = userRepository.findByEmail(email).orElseThrow();
//        Event event = getEvent(eventId);
//        RSVP rsvp = rsvpRepository.findByUserAndEvent(user, event)
//                .orElseThrow(() -> new RuntimeException("Not joined"));
//        rsvpRepository.delete(rsvp);
//        return "Left event successfully!";
//    }
}