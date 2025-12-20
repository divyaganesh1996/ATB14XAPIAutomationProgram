package com.thetestingacademy.ex_04_RestAssured_HttpMethod.ex_04_PATCH;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;
public class APITesting01_PATCH_NONBddStyle {
//  PUT
    // Pre - Req.
    // token, booking id - A

//    public void get_token(){ }
//    public void get_booking_id(){}


    RequestSpecification r;
    Response response;
    ValidatableResponse vr;



    @Test
    public void test_put_non_bdd() {



        String token = "30ef21f96d4649f";
        String bookingid = "3662";

        // Faker lib

        Faker faker = new Faker();

        String firstName = faker.name().firstName();
        String lastname = faker.name().lastName();
        System.out.println(firstName);
        System.out.println(lastname);

        String payload = "{\n" +
                "    \"firstname\" : \""+firstName+"\",\n" +
                "    \"lastname\" : \""+lastname+"\",\n" +
                "}";


        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/" + bookingid);

        r.contentType(ContentType.JSON);
        r.cookie("token", token);
//        r.auth().digest()
        // r.auth().basic()
        r.body(payload).log().all();


        response = r.when().log().all().patch();


        vr = response.then().log().all();
        vr.statusCode(200);












    }

}
