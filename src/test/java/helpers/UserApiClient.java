package helpers;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/api";

    public UserApiClient() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.useRelaxedHTTPSValidation();
    }

    @Step("Создать пользователя через API")
    public Response createUser(User user) {
        return given()
                .filter(new RequestLoggingFilter())
                .filter(new ResponseLoggingFilter())
                .header("Content-type", "application/json")
                .body(user.toJson())
                .post("/auth/register");
    }

    @Step("Создать пользователя и получить токен")
    public String createUserAndGetToken(User user) {
        Response response = createUser(user);
        return response.path("accessToken");
    }

    @Step("Авторизовать пользователя через API")
    public Response loginUser(String email, String password) {
        String body = "{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}";
        return given()
                .filter(new RequestLoggingFilter())
                .filter(new ResponseLoggingFilter())
                .header("Content-type", "application/json")
                .body(body)
                .post("/auth/login");
    }

    @Step("Авторизоваться и получить токен")
    public String loginAndGetToken(String email, String password) {
        Response response = loginUser(email, password);
        return response.path("accessToken");
    }

    @Step("Удалить пользователя через API")
    public Response deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) {
            return null;
        }
        return given()
                .filter(new RequestLoggingFilter())
                .filter(new ResponseLoggingFilter())
                .header("Authorization", accessToken)
                .delete("/auth/user");
    }
}
