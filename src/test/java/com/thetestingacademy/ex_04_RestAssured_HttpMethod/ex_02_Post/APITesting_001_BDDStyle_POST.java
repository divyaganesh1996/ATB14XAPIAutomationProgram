package com.thetestingacademy.ex_04_RestAssured_HttpMethod.ex_02_Post;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class APITesting_001_BDDStyle_POST {

@Test
    public  void Test_POST_AUTH_TOK€EN()
    {
        String payload = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

        RestAssured
                .given()
                .baseUri("https://restful-booker.herokuapp.com")
                .basePath("/auth")
                .contentType(ContentType.JSON)
                .body(payload)
                .log().all()

                .when().post()

                .then().log().all().statusCode(200);



    }

}
