package ru.yandex.practicum.stellarburgers.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.practicum.stellarburgers.model.OrderRequest;

import static io.restassured.RestAssured.given;

public class OrderClient extends BaseClient {

    @Step("Создать заказ с авторизацией")
    public Response createOrder(String accessToken, OrderRequest orderRequest) {
        return given()
                .spec(requestSpec())
                .header("Authorization", accessToken)
                .body(orderRequest.toRequestBody())
                .when()
                .post(ApiConfig.ORDERS_PATH);
    }

    @Step("Создать заказ без авторизации")
    public Response createOrderWithoutAuth(OrderRequest orderRequest) {
        return given()
                .spec(requestSpec())
                .body(orderRequest.toRequestBody())
                .when()
                .post(ApiConfig.ORDERS_PATH);
    }

    @Step("Получить заказы пользователя с авторизацией")
    public Response getOrders(String accessToken) {
        return given()
                .spec(requestSpec())
                .header("Authorization", accessToken)
                .when()
                .get(ApiConfig.ORDERS_PATH);
    }

    @Step("Получить заказы пользователя без авторизации")
    public Response getOrdersWithoutAuth() {
        return given()
                .spec(requestSpec())
                .when()
                .get(ApiConfig.ORDERS_PATH);
    }
}
