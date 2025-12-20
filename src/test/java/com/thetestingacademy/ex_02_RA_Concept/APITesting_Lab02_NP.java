package com.thetestingacademy.ex_02_RA_Concept;

public class APITesting_Lab02_NP {

    public void step1()
    {
        System.out.println("step1");
    }
    public void step2()
    {
        System.out.println("step2");
    }
    public void step3()
    {
        System.out.println("step3");
    }

    public static void main(String[] args) {
        APITesting_Lab02_NP np = new APITesting_Lab02_NP();
        np.step1();//not a builder pattern
        np.step2();
        np.step3();
    }

}
