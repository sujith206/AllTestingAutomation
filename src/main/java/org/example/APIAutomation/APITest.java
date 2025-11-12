package org.example.APIAutomation;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class APITest {
    Response response;
    public APITest(){
        RestAssured.baseURI ="https://bookstore.toolsqa.com/";
        RestAssured.useRelaxedHTTPSValidation();

    }



    @Test
    public void createUser(){

        String requestBody = "{\n" +
                "                \"userName\": \"sam\",\n" +
                "                \"password\": \"Abc@123jad78587iu\"\n" +
                "}";
        response = given()
                .header("Content-Type","application/json")
                .body(requestBody)
                .when()
                .post("/Account/V1/User")
                .then()
                .extract().response();
        response.prettyPrint();
        System.out.println("The Response String: "+response.body().asString());
    }

    @Test
    void createUserMethod()
    {
//double random= Math.random();
//String username="Rama"+random;
        RestAssured.useRelaxedHTTPSValidation();
        String userDetails="{\n" +
                "                \"userName\": \"sam\",\n" +
                "                \"password\": \"abc@123\"\n" +
                "}";
//        JSONObject requestParams = new JSONObject();
//        requestParams.put("userName", "Reena123");
//        requestParams.put("password", "Test@1234");

        response = given()
                .header("Content-Type","application/json")
//.body(userDetails)
                .body(userDetails)
                .when()
                .post("/Account/v1/User")
                .then()
                .extract().response();

        response.prettyPrint();
    }

    @Test
    void generateToken(){
        RestAssured.useRelaxedHTTPSValidation();

    }

    @Test
    public void getUser(){
        RestAssured.useRelaxedHTTPSValidation();

    }
}
