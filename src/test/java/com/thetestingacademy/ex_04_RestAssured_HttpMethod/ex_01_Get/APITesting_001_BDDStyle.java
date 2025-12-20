package com.thetestingacademy.ex_04_RestAssured_HttpMethod.ex_01_Get;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_001_BDDStyle {
    @Test
    public  void test_Positive_TC1()
    {
        String pincode = "560015";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);

    }
}
