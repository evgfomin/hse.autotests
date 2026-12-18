package org.example.tests;

import org.example.pages.CartPage;
import org.example.pages.ProductsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CartTests extends BaseUiTestForSelenium {
    private final ProductsPage productsPage = new ProductsPage(getDriver());
    private final CartPage cartPage = new CartPage(getDriver());

    @Test
    @DisplayName("Проверка добавления одного товара в корзину")
    public void addProductTest() {
        String product = "Уха по-Царски";
        productsPage.setAddress("Ленинградский проспект, 36с41");
        productsPage.addProductsToCart("Сокровища морей", product);

        Assertions.assertEquals(1, cartPage.getCountOfProducts(product),
                "Ожидаемое число товара в корзине отличается от фактического");
    }
}
