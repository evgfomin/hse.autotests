package org.example.tests;

import org.example.pages.CartPage;
import org.example.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CheckoutTests extends BaseUiTestForSelenium {

    private final ProductsPage productsPage = new ProductsPage(getDriver());
    private final CartPage cartPage = new CartPage(getDriver());

    @Test
    @DisplayName("Проверка успешного перехода на форму заказа")
    public void addProductTest() {
        productsPage.setAddress("Ленинградский проспект, 36с41");
        productsPage.addProductsToCart("Сокровища морей",
                "Уха по-Царски", "Стейк из палтуса");
        cartPage.checkout();
    }
}
