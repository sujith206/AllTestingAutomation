package org.example.TestNGPractise;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ParallelTest1 {
    WebDriver driver;

    @BeforeMethod
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver =new ChromeDriver();

    }

    @Test(priority = 1)
    public void loginToApplication(){
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Assert.assertEquals(driver.getTitle(),"OrangeHRM","Actual value is matching with Expected");
    }

    @Test(priority = 2)
    void checkLogoDisplayed() throws InterruptedException{
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);
        WebElement logo = driver.findElement(By.xpath("//*[@alt='company-branding']"));
        Assert.assertTrue(logo.isDisplayed(),"logo is displayed");

    }
    @AfterMethod
    void tearDown(){
        driver.quit();
    }

}
