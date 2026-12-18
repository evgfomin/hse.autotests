package org.example.tests;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public abstract class BaseUiTestForSelenium {
    private WebDriver driver;

    public WebDriver getDriver() {
        if (driver == null) {
            setUpAntiBot();
        }
        return driver;
    }

    private void setUpAntiBot() {
        ChromeOptions options = new ChromeOptions();
        options
                .setExperimentalOption("excludeSwitches", List.of("enable-automation"))
                .setExperimentalOption("useAutomationExtension", false)
                .addArguments("--disable-blink-features=AutomationControlled")
                .addArguments("--disable-infobars")
                .addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        this.driver = new ChromeDriver(options);
    }

    @AfterEach
    protected void tearDown() {
        driver.quit();
    }
}
