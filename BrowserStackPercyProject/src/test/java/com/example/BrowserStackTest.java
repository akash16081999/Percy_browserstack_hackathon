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
       // bstackOptions.put("userName", "akash_ZT95yr");
       bstackOptions.put("userName", System.getProperty("userName"));
       bstackOptions.put("accessKey", System.getProperty("accessKey"));
       // bstackOptions.put("accessKey", "E6MvZVZDbdCLTU7chtGF");
       // bstackOptions.put("os", "Windows");
        bstackOptions.put("os", System.getProperty("os"));
       // bstackOptions.put("osVersion", "11");
        bstackOptions.put("osVersion", System.getProperty("osVersion"));
        bstackOptions.put("browserName", "Chrome");
        bstackOptions.put("sessionName", "Mission_Pixel_Perfect_1");
        bstackOptions.put("buildName", "Mission_6_Attempt_Final");
        capabilities.setCapability("bstack:options", bstackOptions);

        // This uses your local Chrome instead of BrowserStack
    driver = new org.openqa.selenium.chrome.ChromeDriver(); 
    driver.manage().window().maximize();
    percy = new Percy(driver);
    }
@Test
public void testVisualRegression() {
    // 1. Load the site
    driver.get("https://ecommercebs.vercel.app/");

    // 2. Wait for the page to settle and take Baseline
    try { Thread.sleep(3000); } catch (InterruptedException e) {}
    percy.snapshot("Baseline - Good State");

    // 3. Find the Toggle Button with a Wait
    try {
        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        
        // This looks for the button that triggers the visual change
        WebElement toggle = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(By.id("toggle-button")));
        
        System.out.println("Button found! Clicking now...");
        toggle.click();

        // 4. Take the Snapshot of the BROKEN state
        percy.snapshot("Changed State - Visual Regression");
        
    } catch (Exception e) {
        System.out.println("Could not find toggle-button. Check if the ID is correct in the browser console.");
    }
}

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
