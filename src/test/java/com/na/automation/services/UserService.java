package com.na.automation.services;

import com.na.automation.model.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private static final String USERS_ENDPOINT = "/users";
    private static final String USER_ENDPOINT = "/users/{id}";

    public Response getUsers() {
        return given().baseUri(BASE_URL)
                .when()
                .get(USERS_ENDPOINT);
    }

    public Response getUser(int id) {
        return given()
                .baseUri(BASE_URL)
                .pathParam("id", id)
                .when()
                .get(USER_ENDPOINT);
    }

    public Response createUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON).body(user)
                .when()
                .post(USERS_ENDPOINT);
    }

    public Response updateUser(int id, User user) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .pathParam("id", id)
                .body(user)
                .when()
                .put(USER_ENDPOINT);
    }

    public Response deleteUser(int id) {
        return given()
                .baseUri(BASE_URL)
                .pathParam("id", id)
                .when()
                .delete(USER_ENDPOINT);
    }
}
