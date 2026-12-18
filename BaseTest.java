
package com.hostel;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;

public class BaseTest {

    protected WebDriver driver;
    private String appUrl;

    @BeforeClass
    public void setUp() {

        System.out.println("Launching Chrome Browser");

        driver = new ChromeDriver();

        URL page = getClass().getClassLoader().getResource("hostel.html");

        if (page == null) {
            throw new RuntimeException("hostel.html file not found!");
        }

        appUrl = page.toExternalForm();

        System.out.println("Chrome Browser Launched Successfully");
    }

    @BeforeMethod
    public void openApplication() {

        driver.get(appUrl);

        System.out.println("Hostel Complaint Application Opened");
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser Closed Successfully");
        }
    }
}
