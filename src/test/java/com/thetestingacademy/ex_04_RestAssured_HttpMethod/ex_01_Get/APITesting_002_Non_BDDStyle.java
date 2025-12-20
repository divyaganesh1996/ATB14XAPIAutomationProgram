package com.thetestingacademy.ex_04_RestAssured_HttpMethod.ex_01_Get;


import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting_002_Non_BDDStyle {

    RequestSpecification r;
    Response rs;
    ValidatableResponse vr;

    String pincode;

    @Test
    public void test_Get_no_BDDStyle()
    {
 pincode="560013";
 //request
 r = RestAssured.given();
 r.baseUri("https://zippopotam.us");
 r.basePath("/in/" +pincode);

 //response
 rs = r.when().log().all().get();
        System.out.println(rs.asString());

 //validate
 vr = rs.then().log().all();
 vr.statusCode(200);
    }
}
