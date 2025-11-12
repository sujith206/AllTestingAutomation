package org.example.TestNGPractise;

import org.testng.annotations.DataProvider;

public class dataStorage {

    @DataProvider (name = "loginCredentials")
    public Object[][] credentials(){
        Object[][] data = {{"sujith.m@gmail.com","sujith"},{"Shiva@gmail.com","Shiva"}};
        return data;
    }
}
