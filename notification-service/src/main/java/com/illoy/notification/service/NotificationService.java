package com.illoy.notification.service;

import com.illoy.dto.UserEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {

    @KafkaListener(topics = "user-events", groupId = "notification-service-group")
    public void handleUserEvent(UserEvent userEvent) {
        log.info("Received UserEvent {}", userEvent);

        sendNotifications(userEvent);
    }

    private void sendNotifications(UserEvent userEvent) {
        if (userEvent.preferences().get("sms")) {
            log.info("User with id = {} : SMS Sent to {}", userEvent.userId(), userEvent.phone());
        }
        if (userEvent.preferences().get("email")) {
            log.info("User with id = {} : Email Sent to {}", userEvent.userId(), userEvent.email());
        }
    }
}
