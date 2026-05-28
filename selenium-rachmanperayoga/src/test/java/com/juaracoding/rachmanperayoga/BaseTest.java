package com.juaracoding.rachmanperayoga;

import com.juaracoding.rachmanperayoga.drivers.DriverSingleton;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static WebDriver driver;

    @BeforeSuite
    public void setupSuite() {
        driver = DriverSingleton.getDriver();
    }

    @AfterSuite
    public void tearDownSuite() {
        // DriverSingleton.quitDriver(); // Dikomen agar browser tidak menutup otomatis
    }
}