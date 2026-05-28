package com.juaracoding.rachmanperayoga;

import com.juaracoding.rachmanperayoga.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test(priority = 1)
    public void testLoginNegatif() {
        loginPage.loginToSauceDemo("standard_user", "wrong_sauce");
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("Username and password do not match"));
        driver.navigate().refresh();
    }

    @Test(priority = 2)
    public void testLoginPositif() {
        loginPage.loginToSauceDemo("standard_user", "secret_sauce");
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
}