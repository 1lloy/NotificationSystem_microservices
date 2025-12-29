package com.illoy.userservice.dto;

import com.illoy.userservice.group.CreateAction;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record UserDto (
        Long id,

        @NotNull(groups = CreateAction.class)
        String email,

        @NotNull(groups = CreateAction.class)
        String phone,

        Map<String, Object> preferences
) {}
