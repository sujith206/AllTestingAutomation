package org.example.UIAutomation.pages;

import org.example.utilis.BaseClass;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class LoginPage extends BaseClass {
    private final By username = By.xpath("//*[@name='username']");
    private final By password = By.xpath("//*[@name='password']");
    private final By login = By.xpath("//*[@type='submit']");


    public void login(){
        waitForElement(username);
        enterText(username,"Admin");
        waitForElement(password);
        enterText(password,"admin123");
        waitForElement(login);
        clickOnElement(login);

    }
}
