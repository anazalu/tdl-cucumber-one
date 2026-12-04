package com.example;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class ApiSteps {
    private String baseUri = "https://automationexercise.com/api";

    @Given("user requests products")
    public ValidatableResponse getProducts() {
        return RestAssured.given()
                // .baseUri(baseUri)
                // .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .log().ifValidationFails()
                .when()
                .get(baseUri + "/productsList")
                .then()
                .statusCode(200);

        // assert response.status_code == 200
        // assert len(str(response.json())) != 0
        // assert 'products' in response.json()
        // assert 'Grunt Blue Slim Fit Jeans' in str(response.json())
        // assert 'Blue Top' in str(response.json())
    }
}
