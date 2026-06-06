package ru.yandex.practicum.stellarburgers.test;

import io.qameta.allure.Epic;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.stellarburgers.client.ApiConfig;
import ru.yandex.practicum.stellarburgers.model.OrderRequest;
import ru.yandex.practicum.stellarburgers.util.UserGenerator;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Epic("API Stellar Burgers")
@DisplayName("Создание заказа")
public class CreateOrderTest extends BaseTest {

    private static final String INVALID_INGREDIENT_ID = "invalidIngredientId123456789012345678";

    @Test
    @DisplayName("с авторизацией")
    public void createOrderWithAuthorization() {
        String accessToken = registerRandomUserAndGetToken();
        List<String> ingredients = ingredientsClient.getIngredientIdsForOrder();

        Response response = orderClient.createOrder(accessToken, new OrderRequest(ingredients));

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true))
                .body(ApiConfig.ORDER_FIELD + "." + ApiConfig.NUMBER_FIELD, notNullValue());
    }

    @Test
    @DisplayName("без авторизации")
    public void createOrderWithoutAuthorization() {
        List<String> ingredients = ingredientsClient.getIngredientIdsForOrder();

        Response response = orderClient.createOrderWithoutAuth(new OrderRequest(ingredients));

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true))
                .body(ApiConfig.ORDER_FIELD + "." + ApiConfig.NUMBER_FIELD, notNullValue());
    }

    @Test
    @DisplayName("с ингредиентами")
    public void createOrderWithIngredients() {
        String accessToken = registerRandomUserAndGetToken();
        List<String> ingredients = ingredientsClient.getIngredientIdsForOrder();

        Response response = orderClient.createOrder(accessToken, new OrderRequest(ingredients));

        response.then()
                .statusCode(STATUS_OK)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(true))
                .body(ApiConfig.ORDER_FIELD + ".ingredients.size()", equalTo(ingredients.size()));
    }

    @Test
    @DisplayName("без ингредиентов")
    public void createOrderWithoutIngredients() {
        String accessToken = registerRandomUserAndGetToken();

        Response response = orderClient.createOrder(accessToken, new OrderRequest(Collections.emptyList()));

        response.then()
                .statusCode(STATUS_BAD_REQUEST)
                .body(ApiConfig.SUCCESS_FIELD, equalTo(false))
                .body(ApiConfig.MESSAGE_FIELD, equalTo(ApiConfig.INGREDIENTS_REQUIRED_MESSAGE));
    }

    @Test
    @DisplayName("с неверным хешем ингредиентов")
    public void createOrderWithInvalidIngredientHash() {
        String accessToken = registerRandomUserAndGetToken();

        Response response = orderClient.createOrder(
                accessToken,
                new OrderRequest(List.of(INVALID_INGREDIENT_ID))
        );

        response.then()
                .statusCode(STATUS_INTERNAL_ERROR);
    }

    private String registerRandomUserAndGetToken() {
        Response registerResponse = registerUserAndRemember(UserGenerator.randomUser());
        return registerResponse.path(ApiConfig.ACCESS_TOKEN_FIELD);
    }
}
