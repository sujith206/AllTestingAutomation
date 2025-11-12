package org.example.utilis;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class BaseClass {

    WebDriver driver;
    public BaseClass(){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
    }
    @BeforeTest
    public void driverSetup(){

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

    }
    public void waitForElement(By elementValue){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.elementToBeClickable(elementValue));
    }

    public void enterText(By elementValue,String value){
        driver.findElement(elementValue).sendKeys(value);
    }

    public void clickOnElement(By elementValue){
        driver.findElement(elementValue).click();
    }
}
