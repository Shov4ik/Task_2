package ru.yandex.practicum.stellarburgers.test;

import io.qameta.allure.Epic;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.stellarburgers.client.ApiConfig;
import ru.yandex.practicum.stellarburgers.model.OrderRequest;
import ru.yandex.practicum.stellarburgers.util.UserGenerator;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Epic("API Stellar Burgers")
@DisplayName("Получение заказов конкретного пользователя")
public class GetUserOrdersTest extends BaseTest {

    @Test
    @DisplayName("авторизованный пользователь")
    public void getOrdersForAuthorizedUser() {
        Response registerResponse = registerUserAndRemember(UserGenerator.randomUser());
        String accessToken = registerResponse.path(ApiConfig.ACCESS_TOKEN_FIELD);

        List<String> ingredients = ingredientsClient.getIngredientIdsForOrder();
        orderClient.createOrder(accessToken, new OrderRequest(ingredients));

        Response response = orderClient.getOrders(accessToken);

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true))
                .body(ApiConfig.ORDERS_FIELD, notNullValue())
                .body(ApiConfig.ORDERS_FIELD + ".size()", equalTo(1));
    }

    @Test
    @DisplayName("неавторизованный пользователь")
    public void getOrdersForUnauthorizedUser() {
        registerUserAndRemember(UserGenerator.randomUser());

        Response response = orderClient.getOrdersWithoutAuth();

        response.then()
                .statusCode(STATUS_UNAUTHORIZED)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(false))
                .body(ApiConfig.MESSAGE_FIELD, equalTo(ApiConfig.UNAUTHORIZED_MESSAGE));
    }
}
