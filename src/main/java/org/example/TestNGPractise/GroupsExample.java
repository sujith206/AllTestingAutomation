package org.example.TestNGPractise;

import org.testng.annotations.Test;

public class GroupsExample {

    @Test(groups = {"sanity","regression"})
    void startCart(){
        System.out.println("The Car is Started :");
    }

    @Test(groups = {"sanity"})
    void runningCar(){
        System.out.println("The Car is running now");
    }

    @Test(groups = {"regression"})
    void carStopped(){
        System.out.println("The car is stopped now");
    }

}
