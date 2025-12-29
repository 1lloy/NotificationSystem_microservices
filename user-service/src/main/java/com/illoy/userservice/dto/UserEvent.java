package com.illoy.userservice.dto;

public record UserEvent (
    Long userId,
    String email,
    String phone,
    String eventType
) {}
