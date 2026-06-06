package ru.yandex.practicum.stellarburgers.test;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import ru.yandex.practicum.stellarburgers.client.IngredientsClient;
import ru.yandex.practicum.stellarburgers.client.OrderClient;
import ru.yandex.practicum.stellarburgers.client.UserClient;
import ru.yandex.practicum.stellarburgers.model.User;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseTest {

    protected static final int STATUS_OK = 200;
    protected static final int STATUS_BAD_REQUEST = 400;
    protected static final int STATUS_UNAUTHORIZED = 401;
    protected static final int STATUS_FORBIDDEN = 403;
    protected static final int STATUS_INTERNAL_ERROR = 500;

    protected final UserClient userClient = new UserClient();
    protected final OrderClient orderClient = new OrderClient();
    protected final IngredientsClient ingredientsClient = new IngredientsClient();

    private final List<String> accessTokensToDelete = new ArrayList<>();

    @AfterEach
    @Step("Удалить созданных тестовых пользователей")
    public void deleteTestUsers() {
        for (String accessToken : accessTokensToDelete) {
            userClient.deleteUser(accessToken);
        }
        accessTokensToDelete.clear();
    }

    @Step("Зарегистрировать пользователя и сохранить токен для удаления")
    protected Response registerUserAndRemember(User user) {
        Response response = userClient.registerUser(user);
        if (response.statusCode() == STATUS_OK) {
            accessTokensToDelete.add(response.path("accessToken"));
        }
        return response;
    }
}
