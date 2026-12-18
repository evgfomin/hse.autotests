package org.example.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class CartPage extends BasePageForSelenium {

    public static final String CART_PAGE_START_URL = "https://eda.yandex.ru/";

    private static final String PRODUCT_NAME_ARIA = "//*[@data-testid='product-card-row-root'][.//*[contains(@aria-label,'%s')]]";
    private static final By PRODUCT_COUNT_ARIA = By.xpath(".//*[@data-testid='item-quantity']//*[text()]");
    private static final By PRODUCT_DECREMENT_COUNT_BUTTON =
            By.xpath(".//button[@data-testid='amount-select-decrement']");

    @FindBy(xpath = "//button[.//*[text()='Далее']]")
    WebElement nextButton;

    @FindBy(xpath = "//button[./*[text()='Очистить']]")
    WebElement clearCartButton;

    public CartPage(WebDriver driver) {
        super(driver);
        Assertions.assertTrue(
                Objects
                        .requireNonNull(getDriver().getCurrentUrl())
                        .startsWith(CART_PAGE_START_URL),
                "Пользователь был перенаправлен на другой URL");
    }

    public int getCountOfProducts(String product) {
        if (getProductInCart(product).isEmpty()) {
            return 0;
        }
        WebElement productInCart = getProductInCart(product).get(0);
        WebElement productCount = productInCart.findElement(PRODUCT_COUNT_ARIA);
        return Integer.parseInt(productCount.getText());
    }

    public CartPage decrementCountOfProduct(String product, int decrement) {
        IntStream
                .rangeClosed(1, decrement)
                .forEach(i -> {
                    int countOfProductInCart = getCountOfProducts(product);
                    int counter = 1;
                    while (countOfProductInCart == getCountOfProducts(product) && counter++ < 3) {
                        System.out.println("Уменьшаем количество существующего в корзине товара на 1");
                        List<WebElement> producrInCart = getProductInCart(product);
                        if (!producrInCart.isEmpty()) {
                            producrInCart
                                    .get(0)
                                    .findElement(PRODUCT_DECREMENT_COUNT_BUTTON)
                                    .click();
                            pause(1);
                        }
                    }
                });
        return this;
    }

    private List<WebElement> getProductInCart(String product) {
        return getDriver().findElements(
                By.xpath(
                        String.format(PRODUCT_NAME_ARIA, product)));
    }

    public CartPage clearCart() {
        clearCartButton.click();
        return this;
    }

    public CheckoutPage checkout() {
        getWait()
                .until(ExpectedConditions.elementToBeClickable(nextButton))
                .click();
        return new CheckoutPage(getDriver());
    }
}