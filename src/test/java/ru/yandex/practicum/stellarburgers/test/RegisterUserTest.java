package ru.yandex.practicum.stellarburgers.test;

import io.qameta.allure.Epic;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.stellarburgers.client.ApiConfig;
import ru.yandex.practicum.stellarburgers.model.User;
import ru.yandex.practicum.stellarburgers.util.UserGenerator;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Epic("API Stellar Burgers")
@DisplayName("Создание пользователя")
public class RegisterUserTest extends BaseTest {

    @Test
    @DisplayName("создать уникального пользователя")
    public void createUniqueUser() {
        User user = UserGenerator.randomUser();

        Response response = registerUserAndRemember(user);

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true))
                .body(ApiConfig.USER_FIELD + "." + ApiConfig.EMAIL_FIELD, equalTo(user.getEmail()))
                .body(ApiConfig.USER_FIELD + "." + ApiConfig.NAME_FIELD, equalTo(user.getName()))
                .body(ApiConfig.ACCESS_TOKEN_FIELD, notNullValue());
    }

    @Test
    @DisplayName("создать пользователя, который уже зарегистрирован")
    public void createAlreadyRegisteredUser() {
        User user = UserGenerator.randomUser();
        registerUserAndRemember(user);

        Response response = userClient.registerUser(user);

        response.then()
                .statusCode(STATUS_FORBIDDEN)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(false))
                .body(ApiConfig.MESSAGE_FIELD, equalTo(ApiConfig.USER_ALREADY_EXISTS_MESSAGE));
    }

    @Test
    @DisplayName("создать пользователя и не заполнить одно из обязательных полей: email")
    public void createUserWithoutEmail() {
        createUserWithoutRequiredField(ApiConfig.EMAIL_FIELD);
    }

    @Test
    @DisplayName("создать пользователя и не заполнить одно из обязательных полей: password")
    public void createUserWithoutPassword() {
        createUserWithoutRequiredField(ApiConfig.PASSWORD_FIELD);
    }

    @Test
    @DisplayName("создать пользователя и не заполнить одно из обязательных полей: name")
    public void createUserWithoutName() {
        createUserWithoutRequiredField(ApiConfig.NAME_FIELD);
    }

    private void createUserWithoutRequiredField(String fieldToExclude) {
        User user = UserGenerator.randomUser();
        Map<String, String> userFields = userFieldsWithout(user, fieldToExclude);

        Response response = userClient.registerUser(userFields);

        response.then()
                .statusCode(STATUS_FORBIDDEN)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(false))
                .body(ApiConfig.MESSAGE_FIELD, equalTo(ApiConfig.REQUIRED_FIELDS_MESSAGE));
    }

    private static Map<String, String> userFieldsWithout(User user, String fieldToExclude) {
        Map<String, String> userFields = new HashMap<>();
        userFields.put(ApiConfig.EMAIL_FIELD, user.getEmail());
        userFields.put(ApiConfig.PASSWORD_FIELD, user.getPassword());
        userFields.put(ApiConfig.NAME_FIELD, user.getName());
        userFields.remove(fieldToExclude);
        return userFields;
    }
}
