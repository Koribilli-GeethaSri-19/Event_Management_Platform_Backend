package com.evnt.mgmt.controller;

import com.evnt.mgmt.service.RSVPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class RSVPController {

    @Autowired
    private RSVPService rsvpService;

    @PostMapping("/{eventId}/join")
    public ResponseEntity<?> joinEvent(@PathVariable Long eventId, Authentication authentication) {
        String email = authentication.getName();
        String message = rsvpService.joinEvent(eventId, email);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/{eventId}/leave")
    public ResponseEntity<?> leaveEvent(@PathVariable Long eventId, Authentication authentication) {
        String email = authentication.getName();
        String message = rsvpService.leaveEvent(eventId, email);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/{eventId}/attendees/count")
    public ResponseEntity<?> attendeeCount(@PathVariable Long eventId) {
        long count = rsvpService.getEventAttendeeCount(eventId);
        return ResponseEntity.ok(count);
    }
}
