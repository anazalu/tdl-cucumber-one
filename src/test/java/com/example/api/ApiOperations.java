package com.example.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

import java.util.HashMap;
import java.util.Map;

public class ApiOperations {

    private String baseUri = "https://jsonplaceholder.typicode.com";

    private Response getCommentsResponse() {
        Response response = RestAssured
            .get(baseUri + "/posts/1/comments");
        return response;
    }

    public Map<String, String> getValuesFromResponse() {
        String json = getCommentsResponse().then().extract().asString();
        JsonPath jsonPath = new JsonPath(json);

        String name = jsonPath.getString("[0].name");
        String email = jsonPath.getString("[0].email");
        String body = jsonPath.getString("[0].body");

        System.out.println(">>> Comment name: " + name);
        System.out.println(">>> Comment email: " + email);
        System.out.println(">>> Comment body: " + body);

        Map<String, String> commentInput = new HashMap<>();
        commentInput.put("name", name);
        commentInput.put("email", email);
        commentInput.put("body", body);

        return commentInput;
    }
}
