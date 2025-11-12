package org.example.TestNGPractise;

import org.testng.annotations.*;

public class TC2 {

    @BeforeClass
    void beforeClass(){
        System.out.println("Executing before class TC2");
    }

    @AfterClass
    void afterClass(){
        System.out.println("Executing after class TC2");
    }

    @BeforeMethod
    void beforeMethod(){
        System.out.println("Executing before method TC2");
    }

    @Test
    public void  test3(){
        System.out.println("Executing test3 TC2");
    }

    @Test
    public void  test4(){
        System.out.println("Executing test4 TC2");
    }
    @AfterMethod
    void afterMethod(){
        System.out.println("Executing after method TC2");
    }

    @BeforeTest
    void beforeTest(){
        System.out.println("Executing before Test TC2");
    }

    @AfterTest
    void afterTest(){
        System.out.println("Executing after Test TC2");
    }
}
