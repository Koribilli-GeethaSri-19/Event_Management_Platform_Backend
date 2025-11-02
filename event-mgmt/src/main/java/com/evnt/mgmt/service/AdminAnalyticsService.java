package com.evnt.mgmt.service;

import com.evnt.mgmt.repository.EventRepository;
import com.evnt.mgmt.repository.RSVPRepository;
import com.evnt.mgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminAnalyticsService {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final RSVPRepository rsvpRepository;

    public Map<String, Object> getSummary() {
        Map<String, Object> stats = new LinkedHashMap<>();

        long totalUsers = userRepository.count();
        long totalEvents = eventRepository.count();

        // ✅ Build top events list safely (avoid Map.of() inference issues)
        List<Map<String, Object>> topEvents = eventRepository.findAll().stream()
                .map(e -> {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("event", e.getTitle());
                    m.put("participants", rsvpRepository.countByEvent(e));
                    return m;
                })
                .sorted((a, b) -> {
                    Long p1 = (Long) a.get("participants");
                    Long p2 = (Long) b.get("participants");
                    return p2.compareTo(p1);
                })
                .limit(5)
                .collect(Collectors.toList());

        stats.put("totalUsers", totalUsers);
        stats.put("totalEvents", totalEvents);
        stats.put("topEvents", topEvents);

        return stats;
    }
}
