package org.example.cucumberPractise.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.io.FileUtils;
import org.example.cucumberPractise.utilities.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class LoginSteps{
    WebDriver driver = DriverFactory.getDriver();

    @Given("user is on login page")
    public void user_is_on_login_page() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//        Thread.sleep(3000);

    }
    @When("user enters valid {string} and {string}")
    public void user_enters_valid_username_and_password(String userName, String passWord) throws Exception{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@name='username']")));
        driver.findElement(By.xpath("//*[@name='username']")).sendKeys(userName);
        driver.findElement(By.xpath("//*[@name='password']")).sendKeys(passWord);
        driver.findElement(By.xpath("//*[@type='submit']")).click();
        Thread.sleep(3000);

    }

    @Given("user launches Redbus application")
    public void user_launches_Redbus_application(){
        driver.get("https://www.redbus.in");
    }
    @When("user enters from and to destination details")
    public void details() {
        driver.findElement(By.xpath("//*[text()='From']")).sendKeys("Gachibowli");

    }

    @Then("user captures screenshot")
    public void capture_screenshot() throws IOException {
        File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File("src/test/resources/Screenshots/Image1.png"));

    }

    @Then("user closes the browser")
    public void closeBrowser(){
        DriverFactory.closeDriver();
    }
}