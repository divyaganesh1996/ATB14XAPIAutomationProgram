package com.thetestingacademy.ex_05_TestNGAdvanceExample;

import org.testng.annotations.Test;

public class APITesting_01_TestNG_Basics {
    public void test_tc1(){
        System.out.println("1");
    }

    @Test
    public void Secondtest_tc2(){
        System.out.println("2");
    }

    @Test//this runs first according to alphabet order
    public void Firsttest_tc3(){
        System.out.println("3");
    }
}
