package org.example.pages;

import org.openqa.selenium.WebDriver;

public abstract class BasePageForSelenium {
    protected final WebDriver driver;

    protected BasePageForSelenium(WebDriver driver) {
        this.driver = driver;
    }
}
