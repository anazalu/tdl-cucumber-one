package com.example.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ApiOperations {

    private String baseUri = "https://jsonplaceholder.typicode.com";

    private Response getCommentsResponse() {
        Response response = RestAssured
            .get(baseUri + "/posts/1/comments");
        String comment = response.body().asPrettyString();
//        System.out.println(">>> Comment full response: " + comment);
        return response;
    }

    public Map<String, String> getValuesFromResponse() {
        Response response = getCommentsResponse();

        String name = response.jsonPath().getString("[0].name");
        String email = response.jsonPath().getString("[0].email");
        String body = response.jsonPath().getString("[0].body");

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
