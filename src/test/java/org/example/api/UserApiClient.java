package org.example.api;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import org.example.model.User;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/api";

    public UserApiClient() {
        RestAssured.baseURI = BASE_URL;
    }

    @Step("Create user via API")
    public Response createUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user.toJson())
                .post("/auth/register");
    }

    @Step("Create user and get access token")
    public String createUserAndGetToken(User user) {
        Response response = createUser(user);
        return response.path("accessToken");
    }

    @Step("Login user via API")
    public Response loginUser(String email, String password) {
        String body = "{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}";
        return given()
                .header("Content-type", "application/json")
                .body(body)
                .post("/auth/login");
    }

    @Step("Login and get access token")
    public String loginAndGetToken(String email, String password) {
        Response response = loginUser(email, password);
        return response.path("accessToken");
    }

    @Step("Delete user via API")
    public Response deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) {
            return null;
        }
        return given()
                .header("Authorization", accessToken)
                .delete("/auth/user");
    }
}
