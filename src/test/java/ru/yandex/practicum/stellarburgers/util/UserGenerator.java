package ru.yandex.practicum.stellarburgers.util;

import ru.yandex.practicum.stellarburgers.model.User;

public final class UserGenerator {

    private static final String DEFAULT_PASSWORD = "password123";
    private static final String DEFAULT_NAME = "Test User";

    private UserGenerator() {
    }

    public static User randomUser() {
        return new User(
                "test-" + System.currentTimeMillis() + "@test.ru",
                DEFAULT_PASSWORD,
                DEFAULT_NAME
        );
    }

    public static String randomEmail() {
        return "test-" + System.currentTimeMillis() + "@test.ru";
    }
}
