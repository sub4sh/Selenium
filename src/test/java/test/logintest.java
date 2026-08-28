package test;

import org.testng.annotations.Test;

import page.basepage;
import page.loginpage;

public class logintest extends basepage {

    @Test
    public void validLogin() {

        loginpage login = new loginpage(driver);

        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
    }
}