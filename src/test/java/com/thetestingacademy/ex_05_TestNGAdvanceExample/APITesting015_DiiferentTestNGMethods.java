package com.thetestingacademy.ex_05_TestNGAdvanceExample;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class APITesting015_DiiferentTestNGMethods {

    //PUT Test Cases
    //get Token
    //get booking Id
    //Updated request
    //Close request

    @BeforeTest
    public  void Get_Token()
    {
        System.out.println("Get Token");
    }

    @BeforeTest
    public  void Get_BookingId()
    {
        System.out.println("Get bookingid");
    }

    @Test
    public void PUT_Test()
    {
        System.out.println("PUT");
    }

    @AfterTest
    public  void Close_Request()
    {
        System.out.println("Close");
    }
}
