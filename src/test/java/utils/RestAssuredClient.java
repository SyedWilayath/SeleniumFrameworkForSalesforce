package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

public class RestAssuredClient {

    public RestAssuredClient(String baseUri) {
        RestAssured.baseURI = baseUri;
    }

    public Response post(String path, Object body, Map<String, String> headers) {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .headers(headers)
                .body(body)
                .when()
                .post(path)
                .then()
                .extract().response();
    }

    public Response get(String path, Map<String, String> headers) {
        return RestAssured.given()
                .headers(headers)
                .when()
                .get(path)
                .then()
                .extract().response();
    }

    // Placeholder: implement OAuth token retrieval for Salesforce
    public String obtainAccessToken(String clientId, String clientSecret, String username, String password) {
        // Implement username-password OAuth token exchange for Salesforce (or use
        // refresh token flow)
        throw new UnsupportedOperationException("Implement Salesforce OAuth token retrieval here");
    }
}
