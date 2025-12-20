package com.thetestingacademy.ex_05_TestNGAdvanceExample;

import org.testng.annotations.Test;

public class APITesting003_TestNG_Priority {

    @Test(priority = 2)
    public void Test_TC1()
    {
        System.out.println("1");
    }

    @Test(priority = 3)
    public void Test_TC2()
    {
        System.out.println("2");
    }

    @Test(priority = 1)
    public void Test_TC3()
    {
        System.out.println("3");
    }
}
