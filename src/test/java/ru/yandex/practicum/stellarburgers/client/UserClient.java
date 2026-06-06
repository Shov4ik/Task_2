package ru.yandex.practicum.stellarburgers.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.practicum.stellarburgers.model.User;
import ru.yandex.practicum.stellarburgers.model.UserCredentials;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserClient extends BaseClient {

    @Step("Зарегистрировать пользователя")
    public Response registerUser(User user) {
        return given()
                .spec(requestSpec())
                .body(user)
                .when()
                .post(ApiConfig.REGISTER_PATH);
    }

    @Step("Зарегистрировать пользователя с незаполненным полем")
    public Response registerUser(Map<String, String> userFields) {
        return given()
                .spec(requestSpec())
                .body(userFields)
                .when()
                .post(ApiConfig.REGISTER_PATH);
    }

    @Step("Авторизовать пользователя")
    public Response loginUser(UserCredentials credentials) {
        return given()
                .spec(requestSpec())
                .body(credentials.toRequestBody())
                .when()
                .post(ApiConfig.LOGIN_PATH);
    }

    @Step("Обновить данные пользователя с авторизацией")
    public Response updateUser(String accessToken, Map<String, String> fields) {
        return given()
                .spec(requestSpec())
                .header("Authorization", accessToken)
                .body(fields)
                .when()
                .patch(ApiConfig.USER_PATH);
    }

    @Step("Обновить данные пользователя без авторизации")
    public Response updateUserWithoutAuth(Map<String, String> fields) {
        return given()
                .spec(requestSpec())
                .body(fields)
                .when()
                .patch(ApiConfig.USER_PATH);
    }

    @Step("Удалить пользователя")
    public void deleteUser(String accessToken) {
        given()
                .spec(requestSpec())
                .header("Authorization", accessToken)
                .when()
                .delete(ApiConfig.USER_PATH);
    }
}
