package org.example;

import org.example.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;

public class LoginTests extends BaseUiTestForSelenium {
    private LoginPage loginPage;

    @BeforeEach
    void setUpLoginPage() {
        loginPage = new LoginPage(driver);
    }
}
