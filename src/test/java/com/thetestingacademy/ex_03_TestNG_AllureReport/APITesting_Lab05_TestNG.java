package com.thetestingacademy.ex_03_TestNG_AllureReport;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class APITesting_Lab05_TestNG {

    String pincode;

    @Test
    public  void test_Positive_TC1()
    {
        pincode = "560015";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);

    }
@Test
    public  void test_Negative_TC2()
    {
        pincode = "@";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);

    }

    @Test
    public  void test_Negative_TC3()
    {
        pincode = "";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);

    }
}
