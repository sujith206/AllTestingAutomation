package org.example.TestNGPractise;

import org.testng.annotations.Test;

public class priority {

    @Test(priority=2)
    public void testOne(){
        System.out.println("This is the first test");
    }

    @Test(priority=1, enabled=false)
    public void testTwo(){
        System.out.println("This is the second test");
    }

    @Test(priority=0, enabled = true)
    public void testThree(){
        System.out.println("This is the third test");
    }

}
