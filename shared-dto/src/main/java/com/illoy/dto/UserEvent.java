package com.illoy.dto;

import java.util.Map;

public record UserEvent (Long userId, String email, String phone, Map<String, Boolean> preferences, String eventType) { }
