package com.example.stepdefs;

import com.example.api.ApiOperations;
import com.example.fixtures.ScenarioContext;
import io.cucumber.java.en.Given;

public class ApiSteps {

    ApiOperations apiOperations = new ApiOperations();
    private final ScenarioContext scenarioContext;

    public ApiSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Given("user requests comments from API")
    public void request_comments() {
        scenarioContext.set("commentInput", apiOperations.getValuesFromResponse());
    }
}
