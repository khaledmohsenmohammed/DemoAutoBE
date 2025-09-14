package io.kliqapp.qa.core;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class ApiClient {
    
    private String baseUrl;
    private RequestSpecification requestSpec;
    
    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.requestSpec = RestAssured.given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json");
    }
    
    /**
     * Make a POST request
     */
    public Response post(String endpoint, Map<String, Object> payload) {
        return requestSpec
                .body(payload)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }
    
    /**
     * Make a GET request
     */
    public Response get(String endpoint) {
        return requestSpec
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }
}
