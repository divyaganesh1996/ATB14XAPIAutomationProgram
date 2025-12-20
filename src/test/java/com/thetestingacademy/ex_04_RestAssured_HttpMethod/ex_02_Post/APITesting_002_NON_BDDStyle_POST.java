package com.thetestingacademy.ex_04_RestAssured_HttpMethod.ex_02_Post;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_002_NON_BDDStyle_POST {

    RequestSpecification r;
    Response rs;
    ValidatableResponse vr;

@Test
    public  void Test_POST_AUTH_TOK€EN_NOnBDD()
    {
        String payload = "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";

       r= RestAssured.given();
                r.baseUri("https://restful-booker.herokuapp.com");
                r.basePath("/auth");
                r.contentType(ContentType.JSON);
                r.body(payload);
                r.log().all();

              rs =   r.when().post();

                vr = rs.then().log().all();
                vr.statusCode(200);



    }

}
