package org.example.TestNGPractise;

import org.testng.annotations.*;

public class TC1 {

    @BeforeClass
    void beforeClass(){
        System.out.println("Executing before class in TC1");
    }

    @AfterClass
    void afterClass(){
        System.out.println("Executing after class TC1");
    }

    @BeforeMethod
    void beforeMethod(){
        System.out.println("Executing before method in TC1");
    }

    @Test
    public void  test1(){
        System.out.println("Executing test1 TC1");
    }

    @Test
    public void  test2(){
        System.out.println("Executing test2 TC1" );
    }
    @AfterMethod
    void afterMethod(){
        System.out.println("Executing after method TC1");
    }

    @BeforeSuite
    void beforeTest(){
        System.out.println("Executing before Suite TC1");
    }

    @AfterSuite
    void afterTest(){
        System.out.println("Executing after Suite TC2");
    }
}
