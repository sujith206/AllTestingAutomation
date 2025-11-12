package org.example.UIAutomation.tests;

import org.example.UIAutomation.pages.LeavePage;
import org.example.UIAutomation.pages.LoginPage;
import org.example.utilis.BaseClass;
import org.testng.annotations.Test;

public class OrangeHRM extends BaseClass {

    @Test
    public void loginFunctionality (){
        LoginPage loginPage = new LoginPage();
        loginPage.login();
    }
}
