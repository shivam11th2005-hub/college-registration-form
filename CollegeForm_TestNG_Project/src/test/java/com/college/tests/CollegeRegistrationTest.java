package com.college.tests;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CollegeRegistrationTest extends BaseTest {

    @Test
    public void textFieldTest() {
        WebElement name = driver.findElement(By.id("fullName"));
        name.sendKeys("Atul Gupta");

        Assert.assertEquals(name.getAttribute("value"), "Atul Gupta");
        Assert.assertTrue(driver.findElement(By.id("introText")).getText().contains("Welcome"));
    }

    @Test
    public void buttonAndSubmitTest() {
        driver.findElement(By.id("fullName")).sendKeys("Atul Gupta");
        driver.findElement(By.id("email")).sendKeys("atul@example.com");
        driver.findElement(By.id("submitBtn")).click();

        String message = driver.findElement(By.id("message")).getText();
        Assert.assertEquals(message, "Registration submitted successfully!");
    }

    @Test
    public void checkboxTest() {
        WebElement sports = driver.findElement(By.id("sports"));
        sports.click();

        Assert.assertTrue(sports.isSelected());
        driver.findElement(By.id("terms")).click();
        Assert.assertTrue(driver.findElement(By.id("terms")).isSelected());
    }

    @Test
    public void clickRadioAndDropdownTest() {
        driver.findElement(By.id("male")).click();
        Assert.assertTrue(driver.findElement(By.id("male")).isSelected());

        driver.findElement(By.id("course")).click();
        driver.findElement(By.xpath("//option[@value='BSc Computer Science']")).click();
        Assert.assertEquals(driver.findElement(By.id("course")).getAttribute("value"),
                "BSc Computer Science");
    }

    @Test
    public void keyboardKeysTest() {
        WebElement name = driver.findElement(By.id("fullName"));
        name.sendKeys("Atul");
        name.sendKeys(Keys.CONTROL, "a");
        name.sendKeys("Atul Gupta");

        Assert.assertEquals(name.getAttribute("value"), "Atul Gupta");

        name.sendKeys(Keys.END);
        name.sendKeys(" Student");
        Assert.assertEquals(name.getAttribute("value"), "Atul Gupta Student");
    }

    @Test
    public void navigationTest() {
        String originalUrl = driver.getCurrentUrl();

        driver.findElement(By.id("courseLink")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("#course"));

        driver.navigate().back();
        Assert.assertEquals(driver.getCurrentUrl(), originalUrl);

        driver.navigate().forward();
        Assert.assertTrue(driver.getCurrentUrl().contains("#course"));

        driver.navigate().refresh();
        Assert.assertTrue(driver.getTitle().contains("College Registration"));
    }

    @Test
    public void manageWindowAndCookiesTest() {
        driver.manage().window().maximize();

        Assert.assertTrue(driver.manage().window().getSize().getWidth() > 0);

        driver.manage().window().setSize(new Dimension(1000, 700));
        int actualWidth = driver.manage().window().getSize().getWidth();

        Assert.assertTrue(Math.abs(actualWidth - 1000) <= 5,
                "Window width should be approximately 1000");

        // Cookie is added on the local website's valid domain.
        driver.get(pageUrl);
        Cookie testCookie = new Cookie("collegeTest", "selenium");
        driver.manage().addCookie(testCookie);

        Cookie savedCookie = driver.manage().getCookieNamed("collegeTest");
        Assert.assertNotNull(savedCookie);
        Assert.assertEquals(savedCookie.getValue(), "selenium");
    }

    @Test
    public void windowsHandleTest() {
        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.id("newTabBtn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> allWindows = driver.getWindowHandles();
        Assert.assertEquals(allWindows.size(), 2);

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        Assert.assertEquals(driver.getTitle(), "College Information");
        Assert.assertTrue(driver.getPageSource().contains("Welcome to our college"));

        driver.close();
        driver.switchTo().window(parentWindow);
        Assert.assertEquals(driver.getTitle(), "College Registration Form");
    }
}
