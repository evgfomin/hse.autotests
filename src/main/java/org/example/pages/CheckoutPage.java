package org.example.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class CheckoutPage extends BasePageForSelenium {

    public static final String CHECKOUT_PAGE_START_URL = "https://eda.yandex.ru/";

    public CheckoutPage(WebDriver driver) {
        super(driver);
        Assertions.assertTrue(
                Objects
                        .requireNonNull(getDriver().getCurrentUrl())
                        .startsWith(CHECKOUT_PAGE_START_URL),
                "Пользователь был перенаправлен на другой URL");
    }

    public void enterCustomerInfo() {
    }

    public void finishOrder() {
    }
}