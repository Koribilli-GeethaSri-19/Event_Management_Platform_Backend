package com.evnt.mgmt.repository;


import com.evnt.mgmt.entity.Event;
import com.evnt.mgmt.entity.RSVP;
import com.evnt.mgmt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RSVPRepository extends JpaRepository<RSVP, Long> {
    Optional<RSVP> findByUserAndEvent(User user, Event event);
    boolean existsByUserAndEvent(User user, Event event);
    Long countByEvent(Event event);
}