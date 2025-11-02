package com.evnt.mgmt.controller;


import com.evnt.mgmt.entity.Event;
import com.evnt.mgmt.entity.User;
import com.evnt.mgmt.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<List<Event>> getAll() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEvent(id));
    }

    @PostMapping
    public ResponseEntity<Event> create(@RequestBody Event event,
                                        @AuthenticationPrincipal User user) {
        String email = (user != null) ? user.getUsername() : null;
        return ResponseEntity.ok(eventService.createEvent(event, email));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> update(@PathVariable Long id, @RequestBody Event event) {
        return ResponseEntity.ok(eventService.updateEvent(id, event));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.ok().build();
    }

    // 🔍 Search & filters
    @GetMapping("/search")
    public ResponseEntity<List<Event>> search(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(eventService.searchEvents(keyword));
    }

    @GetMapping("/filter/category")
    public ResponseEntity<List<Event>> filterByCategory(@RequestParam String category) {
        return ResponseEntity.ok(eventService.filterByCategory(category));
    }

    @GetMapping("/filter/location")
    public ResponseEntity<List<Event>> filterByLocation(@RequestParam String location) {
        return ResponseEntity.ok(eventService.filterByLocation(location));
    }

    @GetMapping("/filter/date")
    public ResponseEntity<List<Event>> filterByDateRange(
            @RequestParam String start,
            @RequestParam String end) {
        LocalDateTime s = LocalDateTime.parse(start);
        LocalDateTime e = LocalDateTime.parse(end);
        return ResponseEntity.ok(eventService.filterByDateRange(s, e));
    }

}
