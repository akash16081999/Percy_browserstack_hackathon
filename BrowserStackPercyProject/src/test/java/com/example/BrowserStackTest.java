package com.example;

import io.percy.selenium.Percy;
import org.openqa.selenium.By;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.net.URL;
import java.util.HashMap;

public class BrowserStackTest {
    private WebDriver driver;
    private Percy percy;

    @BeforeMethod
    public void setUp() throws Exception {
        Thread.sleep(10000);
        MutableCapabilities capabilities = new MutableCapabilities();
        HashMap<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("userName", "akash_ZT95yr");
        bstackOptions.put("accessKey", "E6MvZVZDbdCLTU7chtGF");
        bstackOptions.put("os", "Windows");
        bstackOptions.put("osVersion", "11");
        bstackOptions.put("browserName", "Chrome");
        bstackOptions.put("sessionName", "Mission_Pixel_Perfect");
        bstackOptions.put("buildName", "Mission_2_Attempt_Final");
        capabilities.setCapability("bstack:options", bstackOptions);

        // This uses your local Chrome instead of BrowserStack
    driver = new org.openqa.selenium.chrome.ChromeDriver(); 
    percy = new Percy(driver);
    }

    @Test
    public void testVisualRegression() {
        // 1. The Baseline: Load page and snapshot
        driver.get("https://ecommercebs.vercel.app/");
        percy.snapshot("Baseline - Login Page");

        // 2. The Changed State: Click the Toggle Button
        // This button is specifically designed for this lab to cause a visual change
        WebElement toggleButton = driver.findElement(By.id("toggle-button")); 
        toggleButton.click();

        // 3. The Capture: Take second snapshot to catch the diff
        percy.snapshot("Changed State - Login Page");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}