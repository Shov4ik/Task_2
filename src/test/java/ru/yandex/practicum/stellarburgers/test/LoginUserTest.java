package ru.yandex.practicum.stellarburgers.test;

import io.qameta.allure.Epic;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.stellarburgers.client.ApiConfig;
import ru.yandex.practicum.stellarburgers.model.User;
import ru.yandex.practicum.stellarburgers.model.UserCredentials;
import ru.yandex.practicum.stellarburgers.util.UserGenerator;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Epic("API Stellar Burgers")
@DisplayName("Логин пользователя")
public class LoginUserTest extends BaseTest {

    @Test
    @DisplayName("логин под существующим пользователем")
    public void loginExistingUser() {
        User user = UserGenerator.randomUser();
        registerUserAndRemember(user);

        Response response = userClient.loginUser(new UserCredentials(user.getEmail(), user.getPassword()));

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true))
                .body(ApiConfig.ACCESS_TOKEN_FIELD, notNullValue())
                .body(ApiConfig.USER_FIELD + "." + ApiConfig.EMAIL_FIELD, equalTo(user.getEmail()))
                .body(ApiConfig.USER_FIELD + "." + ApiConfig.NAME_FIELD, equalTo(user.getName()));
    }

    @Test
    @DisplayName("логин с неверным логином и паролем")
    public void loginWithWrongCredentials() {
        User user = UserGenerator.randomUser();
        registerUserAndRemember(user);

        Response response = userClient.loginUser(
                new UserCredentials(user.getEmail(), "wrongPassword")
        );

        response.then()
                .statusCode(STATUS_UNAUTHORIZED)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(false))
                .body(ApiConfig.MESSAGE_FIELD, equalTo(ApiConfig.INCORRECT_CREDENTIALS_MESSAGE));
    }
}
