package org.example.TestNGPractise;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {

    @Test
    void carStart(){
        System.out.println("The Car is Started");
        Assert.fail();
    }

    @Test(dependsOnMethods = "carStart")
    void carRunning(){
        System.out.println("The Car is Running");
    }

    @Test
    void carStopped(){
        System.out.println("The Car is Stopped");
    }

    @Test(dependsOnMethods = {"carRunning","carStopped"},alwaysRun = true)
    void carParking(){
        System.out.println("The car is Parked");
    }
}
