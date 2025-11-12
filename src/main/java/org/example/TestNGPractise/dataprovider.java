package org.example.TestNGPractise;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {

    @DataProvider(name = "loginDetails")
    public Object[][] getData(){
        Object[][] data = {{"sujith.m@gmail.com","sujith"},{"Ganesh@gmail.com","Ganesh"},{"Shiva@gmail.com","Shiva"}};
        return data;
    }

    /** Here we are accessing data provider from other class then we need to specify
    dataProviderClass name also
     * Else we can just specify the name of the dataProvider
     *
     **/
    @Test (dataProvider = "loginCredentials" , dataProviderClass = dataStorage.class)
    void loginTest(String email, String password){
        System.out.println("Email  :"+ email +"   "+ "Password:"+password);
    }
}
