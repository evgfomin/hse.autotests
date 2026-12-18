package org.example.tests;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public abstract class BaseUiTestForSelenium {
    private WebDriver driver;

    public WebDriver getDriver() {
        if (driver == null) {
            setUpAntiBot();
        }
        return driver;
    }

    protected Locale browserLocale() {
        return Locale.forLanguageTag("ru-RU");
    }

    private void setUpAntiBot() {
        Locale locale = browserLocale();
        ChromeOptions options = new ChromeOptions();
        options
                .addArguments("--lang=" + locale.toLanguageTag())
                .setExperimentalOption("prefs", Map.of(
                        "intl.accept_languages", locale.toLanguageTag() + "," + locale.getLanguage(),
                        "profile.default_content_setting_values.geolocation", 2))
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
