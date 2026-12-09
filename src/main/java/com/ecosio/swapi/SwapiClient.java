package com.ecosio.swapi;

import com.ecosio.config.Configuration;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import jakarta.ws.rs.core.Response.Status;

import static io.restassured.RestAssured.given;

public final class SwapiClient   {

    private final String baseUrl;

    public SwapiClient() {
        this(Configuration.apiBaseUrl());
    }

    public SwapiClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    <T> T get(String relativePath, Class<T> responseType) {
        return given()
                .baseUri(baseUrl)
                .filter(new AllureRestAssured())
                .accept(ContentType.JSON)
                .get(relativePath)
                .then()
                .statusCode(Status.OK.getStatusCode())
                .extract()
                .as(responseType);
    }
}
