package org.example.tests.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;

public class LoginPage extends BasePageForSelenium {
    public static final String LOGIN_PAGE_URL = "https://eda.yandex.ru/";

    @FindBy(xpath = "//button[./*[text()='Log in']]")
    WebElement enterButton;

    @FindBy(xpath = "//button[./*[text()='More']]")
    WebElement moreButton;

    @FindBy(xpath = "//*[@data-testid='heading-title' and contains(text(),'Log in') and contains(text(),'username')]")
    WebElement enterWithLoginFromMenu;

    @FindBy(xpath = "//input[@placeholder='Username or email']")
    WebElement loginOrEmailInput;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordInput;

    @FindBy(xpath = "//button[./*[text()='Next']]")
    WebElement nextButton;

    @FindBy(css = "[data-testid='error-message']")
    WebElement errorMessageAria;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        Assertions.assertTrue(
                Objects
                        .requireNonNull(getDriver().getCurrentUrl())
                        .startsWith(LOGIN_PAGE_URL),
                "Пользователь был перенаправлен на другой URL");
        return this;
    }

    public LoginPage login(String login, String password) {
        getWait()
                .until(ExpectedConditions.visibilityOf(enterButton))
                .click();
        moreButton.click();
        enterWithLoginFromMenu.click();
        loginOrEmailInput.sendKeys(login);
        enterButton.click();

        WebElement result = getWait()
                .withMessage("После ввода логина не появилось ни сообщение об ошибке, ни поле пароля")
                .until(driver -> {
                    if (isVisible(errorMessageAria)) {
                        return errorMessageAria;
                    }
                    return isVisible(passwordInput) ? passwordInput : null;
                });
        if (result == passwordInput) {
            fillPassword(password);
        }
        return this;
    }

    private boolean isVisible(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return getWait()
                .withMessage("Форма входа не показала текст ошибки")
                .until(driver -> {
                    if (!errorMessageAria.isDisplayed()) {
                        return null;
                    }
                    String text = errorMessageAria.getText();
                    return text.isBlank() ? null : text;
                });
    }

    private void fillPassword(String password) {
        passwordInput.sendKeys(password);
        if (nextButton.isEnabled()) {
            nextButton.click();
        } else {
            passwordInput.sendKeys(Keys.ENTER);
        }
    }
}
