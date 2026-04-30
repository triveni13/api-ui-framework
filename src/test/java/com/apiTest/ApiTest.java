package com.apiTest;

import constants.CommonConstants;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LogUtil;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = CommonConstants.API_BASE_URI;
        LogUtil.info("API Base URI set to: " + CommonConstants.API_BASE_URI);
    }

    @Test(description = "POST /users - Create user and validate status 201", priority = 0)
    public void testCreateUser() {
        String requestBody = String.format("""
                {
                    "name": "%s",
                    "job": "%s"
                }
                """, CommonConstants.CREATE_USER_NAME, CommonConstants.CREATE_USER_JOB);

        LogUtil.info("Sending POST request to " + CommonConstants.USERS_ENDPOINT
                + " with name: " + CommonConstants.CREATE_USER_NAME
                + ", job: " + CommonConstants.CREATE_USER_JOB);

        Response response = given()
                .baseUri(CommonConstants.API_BASE_URI)
                .header("Content-Type", CommonConstants.CONTENT_TYPE_JSON)
                .header(CommonConstants.API_KEY_HEADER, CommonConstants.API_KEY)
                .body(requestBody)
                .when()
                .post(CommonConstants.USERS_ENDPOINT)
                .then()
                .statusCode(CommonConstants.STATUS_CREATED)
                .body("name", equalTo(CommonConstants.CREATE_USER_NAME))
                .body("job", equalTo(CommonConstants.CREATE_USER_JOB))
                .body("id", notNullValue())
                .body("createdAt", notNullValue())
                .extract().response();

        String name = response.jsonPath().getString("name");
        Assert.assertEquals(name, CommonConstants.CREATE_USER_NAME,
                "Created user name should be '" + CommonConstants.CREATE_USER_NAME + "'");

        String id = response.jsonPath().getString("id");
        Assert.assertNotNull(id, "Created user should have an ID");

        String createdAt = response.jsonPath().getString("createdAt");
        Assert.assertNotNull(createdAt, "Created user should have a createdAt timestamp");

        LogUtil.info("Create user test passed - ID: " + id + ", Name: " + name);
    }

    @Test(description = "GET /users/2 - Validate status 200 and response contains id: 2", priority = 1)
    public void testGetUserById() {
        LogUtil.info("Sending GET request to " + CommonConstants.USER_BY_ID_ENDPOINT);

        Response response = given()
                .header("Content-Type", CommonConstants.CONTENT_TYPE_JSON)
                .header(CommonConstants.API_KEY_HEADER, CommonConstants.API_KEY)
                .when()
                .get(CommonConstants.USER_BY_ID_ENDPOINT)
                .then()
                .statusCode(CommonConstants.STATUS_OK)
                .body("data.id", equalTo(CommonConstants.EXPECTED_USER_ID))
                .body("data.email", equalTo(CommonConstants.EXPECTED_USER_EMAIL))
                .body("data.first_name", equalTo(CommonConstants.EXPECTED_USER_FIRST_NAME))
                .body("data.last_name", equalTo(CommonConstants.EXPECTED_USER_LAST_NAME))
                .extract().response();

        int userId = response.jsonPath().getInt("data.id");
        Assert.assertEquals(userId, CommonConstants.EXPECTED_USER_ID, "User ID should be 2");

        String email = response.jsonPath().getString("data.email");
        Assert.assertNotNull(email, "Email should not be null");

        LogUtil.info("GET user test passed - User ID: " + userId + ", Email: " + email);
    }

    @Test(description = "DELETE /users/2 - Validate status code 204", priority = 2)
    public void testDeleteUser() {
        LogUtil.info("Sending DELETE request to " + CommonConstants.USER_BY_ID_ENDPOINT);

        given()
                .header("Content-Type", CommonConstants.CONTENT_TYPE_JSON)
                .header(CommonConstants.API_KEY_HEADER, CommonConstants.API_KEY)
                .when()
                .delete(CommonConstants.USER_BY_ID_ENDPOINT)
                .then()
                .statusCode(CommonConstants.STATUS_NO_CONTENT);

        LogUtil.info("Delete user test passed - Status 204 received");
    }
}
