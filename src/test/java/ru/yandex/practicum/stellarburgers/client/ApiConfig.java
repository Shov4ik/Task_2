package ru.yandex.practicum.stellarburgers.client;

public final class ApiConfig {

    public static final String BASE_URI = "https://qa-stellarburgers.education-services.ru/";

    public static final String REGISTER_PATH = "api/auth/register";
    public static final String LOGIN_PATH = "api/auth/login";
    public static final String USER_PATH = "api/auth/user";
    public static final String ORDERS_PATH = "api/orders";
    public static final String INGREDIENTS_PATH = "api/ingredients";

    public static final String EMAIL_FIELD = "email";
    public static final String PASSWORD_FIELD = "password";
    public static final String NAME_FIELD = "name";
    public static final String SUCCESS_FIELD = "success";
    public static final String MESSAGE_FIELD = "message";
    public static final String ACCESS_TOKEN_FIELD = "accessToken";
    public static final String USER_FIELD = "user";
    public static final String ORDERS_FIELD = "orders";
    public static final String ORDER_FIELD = "order";
    public static final String NUMBER_FIELD = "number";

    public static final String USER_ALREADY_EXISTS_MESSAGE = "User already exists";
    public static final String REQUIRED_FIELDS_MESSAGE = "Email, password and name are required fields";
    public static final String INCORRECT_CREDENTIALS_MESSAGE = "email or password are incorrect";
    public static final String UNAUTHORIZED_MESSAGE = "You should be authorised";
    public static final String INGREDIENTS_REQUIRED_MESSAGE = "Ingredient ids must be provided";

    private ApiConfig() {
    }
}
