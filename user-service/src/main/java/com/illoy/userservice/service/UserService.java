package com.illoy.userservice.service;

import com.illoy.dto.UserEvent;
import com.illoy.userservice.db.entity.User;
import com.illoy.userservice.dto.UserDto;
import com.illoy.userservice.exception.EntityAlreadyExistsException;
import com.illoy.userservice.mapper.UserMapper;
import com.illoy.userservice.repository.NotificationLogRepository;
import com.illoy.userservice.repository.UserRepository;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@SuppressWarnings("NullableProblems")
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final NotificationLogRepository logRepository;
    private final UserMapper userMapper;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public UserDto createUser(UserDto userDto) {
        if (userRepository.existsByEmailOrPhoneForUpdate(userDto.email(), userDto.phone())) {
            throw new EntityAlreadyExistsException("User with this email/phone already exists");
        }

        User user = userMapper.toEntity(userDto);

        if (user.getPreferences() == null) {
            user.setPreferences(Map.of("sms", true, "email", true));
        }

        User createdUser = userRepository.save(user);

        UserEvent event = new UserEvent(
                createdUser.getId(),
                createdUser.getEmail(),
                createdUser.getPhone(),
                createdUser.getPreferences(),
                "user.created");

        kafkaTemplate.send("user-events", "user.created", event);

        // сохранение лога в таблице (чтобы проверять, что сервис выполнил отправку event в kafka
        logRepository.logUserEvent(event);

        return userMapper.toDto(createdUser);
    }
}
