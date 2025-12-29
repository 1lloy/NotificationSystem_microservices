package com.illoy.userservice.repository;

import com.illoy.userservice.dto.UserEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class NotificationLogRepository {
    private final NamedParameterJdbcTemplate template;

    public void logUserEvent(UserEvent event){
        String sql = "INSERT INTO notifications_log (user_id, event_type) VALUES (:userId, :eventType)";

        Map<String, Object> map = new HashMap<>();
        map.put("userId", event.userId());
        map.put("eventType", event.eventType());
        template.update(sql, map);
    }
}
