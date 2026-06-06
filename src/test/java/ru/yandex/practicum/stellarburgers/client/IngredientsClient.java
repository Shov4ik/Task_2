package ru.yandex.practicum.stellarburgers.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class IngredientsClient extends BaseClient {

    @Step("Получить список ингредиентов")
    public Response getIngredients() {
        return given()
                .spec(requestSpec())
                .when()
                .get(ApiConfig.INGREDIENTS_PATH);
    }

    @Step("Получить идентификаторы ингредиентов для заказа")
    public List<String> getIngredientIdsForOrder() {
        Response response = getIngredients();
        String bunId = response.jsonPath().getString("data.find { it.type == 'bun' }._id");
        String mainId = response.jsonPath().getString("data.find { it.type == 'main' }._id");
        return List.of(bunId, mainId, bunId);
    }
}
