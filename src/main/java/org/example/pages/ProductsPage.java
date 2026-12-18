package org.example.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Objects;
import java.util.Set;

public class ProductsPage extends BasePageForSelenium {

    public static final String PRODUCT_PAGE_URL = "https://eda.yandex.ru/";

    private static final By ADD_TO_CART_BUTTON_BY = By.xpath(".//button[@aria-label='В корзину']");
    private static final By ADD_EXISTED_TO_CART_BUTTON_BY =
            By.xpath(".//*[@data-testid='product-card-v2-counter-plus-mini-icon']");
    private static final String PRODUCT_NAME_ARIA = ".//button[contains(@aria-label,'%s')]";
    private static final By PRODUCT_COUNT_ARIA =
            By.xpath(".//*[@data-testid='product-card-v2-counter-count']//*[text()]");

    @FindBy(xpath = "//input[@placeholder='Искать в Еде']")
    WebElement searchInput;

    @FindBy(xpath = "//*[@data-testid='place-header-title' and text()]")
    List<WebElement> resultsOfSearchPoint;

    @FindBy(xpath = "//*[contains(@class,'ProductCard')][.//*[@aria-label]]")
    List<WebElement> resultsOfSearchProductsFromPoint;

    @FindBy(xpath = "//button[.//*[text()='Укажите адрес']]")
    WebElement setAddressButton;

    @FindBy(xpath = "//input[@placeholder='Введите улицу и дом']")
    WebElement addressInput;

    @FindBy(xpath = "//button[.//*[text()='Ок']]")
    WebElement okButton;

    public ProductsPage(WebDriver driver) {
        super(driver);
        Assertions.assertTrue(
                Objects
                        .requireNonNull(getDriver().getCurrentUrl())
                        .startsWith(PRODUCT_PAGE_URL),
                "Пользователь был перенаправлен на другой URL");
    }

    public void setAddress(String address) {
        getWait()
                .until(ExpectedConditions.elementToBeClickable(setAddressButton))
                .click();
        addressInput.sendKeys(address, Keys.ENTER);
        getWait()
                .until(ExpectedConditions.elementToBeClickable(okButton))
                .click();
    }

    public CartPage openCart(CartPage cartPage) {
        return cartPage;
    }

    public void addProductsToCart(String point, String... products) {
        selectPoint(point);
        for (String product : products) {
            addProductToCart(product);
        }
    }

    private void selectPoint(String point) {
        getWait()
                .until(ExpectedConditions.visibilityOf(searchInput))
                .sendKeys(point, Keys.ENTER);
        Set<String> windows = getDriver().getWindowHandles();
        getWait().withMessage("В поиске нет кафе: " + point)
                .until(driver -> resultsOfSearchPoint.stream()
                        .filter(result -> point.equalsIgnoreCase(result.getText().strip()))
                        .findFirst().orElse(null))
                .click();
        getWait().withMessage("Не открылось меню кафе: " + point).until(driver -> {
            driver.getWindowHandles().stream()
                    .filter(handle -> !windows.contains(handle))
                    .findFirst()
                    .ifPresent(handle -> driver.switchTo().window(handle));
            return resultsOfSearchProductsFromPoint.stream().anyMatch(WebElement::isDisplayed);
        });
    }

    private void addProductToCart(String product) {
        try {
            getProductWithName(product)
                    .findElement(ADD_TO_CART_BUTTON_BY)
                    .click();
        } catch (NoSuchElementException e) {
            System.out.println("Товар уже добавлен в корзину:\n" + e.getMessage());
            System.out.println("Увеличиваем количество существующего в корзине товара на 1");
            String count = getProductWithName(product).findElement(PRODUCT_COUNT_ARIA).getText();
            getProductWithName(product).findElement(ADD_EXISTED_TO_CART_BUTTON_BY).click();
            getWait().withMessage("Количество товара не изменилось: " + product)
                    .until(driver -> !count.equals(getProductWithName(product)
                            .findElement(PRODUCT_COUNT_ARIA).getText()));
        }
    }

    private WebElement getProductWithName(String product) {
        return resultsOfSearchProductsFromPoint
                .stream()
                .filter(result -> !result
                        .findElements(
                                By.xpath(
                                        String.format(PRODUCT_NAME_ARIA, product)))
                        .isEmpty())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Искомого продукта нет в каталоге кафе: " + product));
    }
}
