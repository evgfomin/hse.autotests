package org.example.tests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public abstract class BasePageForSelenium {
    public static final String START_URL = "https://eda.yandex.ru/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebDriver getDriver() {
        return driver;
    }

    public WebDriverWait getWait() {
        return wait;
    }

    protected BasePageForSelenium(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(19));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        if (!Objects.requireNonNull(this.driver.getCurrentUrl()).startsWith(START_URL)) {
            this.driver.get(START_URL);
        }
    }
}