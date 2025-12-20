package com.thetestingacademy.ex_02_RA_Concept;

public class APITesting_Lab03_BuilderPattern {
    public APITesting_Lab03_BuilderPattern step1()
    {
        System.out.println("step1");
        return  this;
    }
    public APITesting_Lab03_BuilderPattern step2()
    {
        System.out.println("step2");
        return this;
    }
    public APITesting_Lab03_BuilderPattern step3(String param1)
    {
        System.out.println("step3");
        return this;
    }
    public static void main(String[] args) {
        APITesting_Lab03_BuilderPattern bp = new APITesting_Lab03_BuilderPattern();

        //String param;
        bp.step1().step2().step3("Divya");
    }

}
