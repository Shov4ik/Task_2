package ru.yandex.practicum.stellarburgers.test;

import io.qameta.allure.Epic;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.stellarburgers.client.ApiConfig;
import ru.yandex.practicum.stellarburgers.model.User;
import ru.yandex.practicum.stellarburgers.model.UserCredentials;
import ru.yandex.practicum.stellarburgers.util.UserGenerator;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;

@Epic("API Stellar Burgers")
@DisplayName("Изменение данных пользователя")
public class UpdateUserTest extends BaseTest {

    @Test
    @DisplayName("с авторизацией: изменение поля name")
    public void updateNameWithAuthorization() {
        updateUserWithAuthorization(ApiConfig.NAME_FIELD, "Новое имя");
    }

    @Test
    @DisplayName("с авторизацией: изменение поля email")
    public void updateEmailWithAuthorization() {
        updateUserWithAuthorization(ApiConfig.EMAIL_FIELD, UserGenerator.randomEmail());
    }

    @Test
    @DisplayName("с авторизацией: изменение поля password")
    public void updatePasswordWithAuthorization() {
        updateUserWithAuthorization(ApiConfig.PASSWORD_FIELD, "newPassword123");
    }

    @Test
    @DisplayName("без авторизации: изменение поля name")
    public void updateNameWithoutAuthorization() {
        updateUserWithoutAuthorization(ApiConfig.NAME_FIELD, "Новое имя");
    }

    @Test
    @DisplayName("без авторизации: изменение поля email")
    public void updateEmailWithoutAuthorization() {
        updateUserWithoutAuthorization(ApiConfig.EMAIL_FIELD, UserGenerator.randomEmail());
    }

    @Test
    @DisplayName("без авторизации: изменение поля password")
    public void updatePasswordWithoutAuthorization() {
        updateUserWithoutAuthorization(ApiConfig.PASSWORD_FIELD, "newPassword123");
    }

    private void updateUserWithAuthorization(String fieldName, String newValue) {
        User user = UserGenerator.randomUser();
        Response registerResponse = registerUserAndRemember(user);
        String accessToken = registerResponse.path(ApiConfig.ACCESS_TOKEN_FIELD);

        Response response = userClient.updateUser(accessToken, Map.of(fieldName, newValue));

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true));

        if (ApiConfig.PASSWORD_FIELD.equals(fieldName)) {
            userClient.loginUser(new UserCredentials(user.getEmail(), newValue)).then()
                    .statusCode(STATUS_OK)
                    .body(ApiConfig.SUCCESS_FIELD, equalTo(true));
        } else {
            response.then()
                    .body(ApiConfig.USER_FIELD + "." + fieldName, equalTo(newValue));
        }
    }

    private void updateUserWithoutAuthorization(String fieldName, String newValue) {
        User user = UserGenerator.randomUser();
        registerUserAndRemember(user);

        Response response = userClient.updateUserWithoutAuth(Map.of(fieldName, newValue));

        response.then()
                .statusCode(STATUS_UNAUTHORIZED)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(false))
                .body(ApiConfig.MESSAGE_FIELD, equalTo(ApiConfig.UNAUTHORIZED_MESSAGE));

        userClient.loginUser(new UserCredentials(user.getEmail(), user.getPassword())).then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.USER_FIELD + "." + ApiConfig.EMAIL_FIELD, equalTo(user.getEmail()))
                .body(ApiConfig.USER_FIELD + "." + ApiConfig.NAME_FIELD, equalTo(user.getName()));
    }
}
