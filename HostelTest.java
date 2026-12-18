
package com.hostel;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HostelTest extends BaseTest {

    @Test
    public void verifyPageTitle() throws InterruptedException {

        String title = driver.getTitle();

        Assert.assertEquals(title, "Hostel Complaint Management System");

        System.out.println("Test 1: Page Title Verified");
        Thread.sleep(2500);
    }
    
    

    @Test
    public void verifyHeading() throws InterruptedException {

        String heading = driver.findElement(By.id("heading")).getText();

        Assert.assertEquals(heading, "Hostel Complaint Form");

        System.out.println("Test 2: Heading Verified");
        Thread.sleep(2500);
    }

    @Test
    public void enterStudentDetails() throws InterruptedException {

        driver.findElement(By.id("name")).sendKeys("Durva");
        driver.findElement(By.id("room")).sendKeys("101");
        driver.findElement(By.id("complaint"))
              .sendKeys("Water supply problem");

        String name = driver.findElement(By.id("name"))
                            .getAttribute("value");

        Assert.assertEquals(name, "Durva");

        System.out.println("Test 3: Student Details Entered");
        Thread.sleep(2500);
    }

    @Test
    public void verifyCheckbox() throws InterruptedException {

        driver.findElement(By.id("water")).click();
        driver.findElement(By.id("electricity")).click();

        Assert.assertTrue(driver.findElement(By.id("water")).isSelected());
        Assert.assertTrue(driver.findElement(By.id("electricity")).isSelected());

        System.out.println("Test 4: Checkboxes Selected");
        Thread.sleep(2500);
    }

    @Test
    public void submitComplaint() throws InterruptedException {

        driver.findElement(By.id("name")).sendKeys("Durva");
        driver.findElement(By.id("room")).sendKeys("101");

        driver.findElement(By.id("complaint"))
              .sendKeys("Electricity problem");

        driver.findElement(By.id("submit")).click();

        String message = driver.findElement(By.id("msg")).getText();

        Assert.assertEquals(message, "Complaint Submitted Successfully!");

        System.out.println("Test 5: Complaint Submitted");
        Thread.sleep(2500);
    }

    @Test
    public void verifyNavigation() throws InterruptedException {

        driver.findElement(By.id("details")).click();

        Assert.assertEquals(driver.getTitle(), "Complaint Details");

        driver.navigate().back();

        Assert.assertEquals(driver.getTitle(),
                "Hostel Complaint Management System");

        System.out.println("Test 6: Navigation Verified");
        Thread.sleep(2500);
    }

    @Test
    public void manageBrowser() throws InterruptedException {

        String detailsUrl = driver.findElement(By.id("details"))
                                   .getAttribute("href");

        driver.navigate().to(detailsUrl);

        Assert.assertEquals(driver.getTitle(), "Complaint Details");

        driver.navigate().back();

        Assert.assertEquals(driver.getTitle(),
                "Hostel Complaint Management System");

        driver.navigate().forward();

        Assert.assertEquals(driver.getTitle(), "Complaint Details");

        driver.navigate().refresh();

        Assert.assertEquals(driver.getTitle(), "Complaint Details");

        System.out.println("Test 7: Browser Navigation Managed");
        Thread.sleep(2500);
    }

    @Test
    public void handleWindow() throws InterruptedException {

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.id("newWindow")).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(d -> d.getWindowHandles().size() == 2);

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                Assert.assertEquals(driver.getTitle(), "Complaint Details");

                System.out.println("New Window Opened Successfully");

                driver.close();
            }
        }

        driver.switchTo().window(parentWindow);

        Assert.assertEquals(driver.getTitle(),
                "Hostel Complaint Management System");

        System.out.println("Test 8: Window Handling Verified");
        Thread.sleep(2500);
    }
}
