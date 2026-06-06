package ru.yandex.practicum.stellarburgers.model;

import lombok.AllArgsConstructor;

import java.util.Map;

@AllArgsConstructor
public class UserCredentials {

    private final String email;
    private final String password;

    public Map<String, String> toRequestBody() {
        return Map.of(
                "email", email,
                "password", password
        );
    }
}
