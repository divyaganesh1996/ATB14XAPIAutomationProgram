package com.thetestingacademy.ex_02_RA_Concept;

import io.restassured.RestAssured;

public class APITesting_Lab04_MultipleTestCases {
    public static void main(String[] args) {
        String pincode = "560015";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);

        pincode = "@";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);

        pincode = "";
        RestAssured
                .given()
                .baseUri("https://zippopotam.us")
                .basePath("/in/" +pincode)
                .when().get()
                .then().log().all().statusCode(200);
    }
}
