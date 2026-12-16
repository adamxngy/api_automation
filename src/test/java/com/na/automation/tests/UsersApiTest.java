package com.na.automation.tests;

import com.na.automation.model.User;
import com.na.automation.services.UserService;
import org.testng.annotations.Test;

import java.util.List;

import static org.hamcrest.Matchers.*;

public class UsersApiTest {
    private final UserService userService = new UserService();

    @Test
    public void statusCode200() {
        userService.getUsers()
                .then()
                .statusCode(200);
    }

    @Test
    public void correctContentTypeHeader() {
        userService.getUsers()
                .then()
                .header("Content-Type", notNullValue())
                .header("Content-Type", equalTo("application/json; charset=utf-8"));
    }

    @Test
    public void arrayOfTenUsers() {
        userService.getUsers()
                .then()
                .body("$", instanceOf(List.class))
                .body("$", hasSize(10));
    }

    @Test
    public void createUser() {
        User user = new User("Jack", "jack24", "jack24@gmail.com");
        userService.createUser(user)
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo(user.getName()))
                .body("username", equalTo(user.getUsername()))
                .body("email", equalTo(user.getEmail()));
    }

    @Test
    public void returnUserById() {
        int id = 1;

        User user_by_id = new User("Leanne Graham", "Bret", "Sincere@april.biz");
        userService.getUser(id)
                .then()
                .statusCode(200)
                .body("id", equalTo(id))
                .body("name", equalTo(user_by_id.getName()))
                .body("username", equalTo(user_by_id.getUsername()))
                .body("email", equalTo(user_by_id.getEmail()));
    }

    @Test
    public void updateUser() {
        int id = 1;

        User body = new User("Grace", "gracegraham", "gracegraham@mail.com");

        userService.updateUser(id, body)
                .then().statusCode(200)
                .body("id", equalTo(id))
                .body("name", equalTo(body.getName()))
                .body("username", equalTo(body.getUsername()))
                .body("email", equalTo(body.getEmail()));
    }

    @Test
    public void deleteUser() {
        int id = 1;
        userService.deleteUser(id)
                .then()
                .statusCode(200)
                .body(equalTo("{}"));
    }
}
