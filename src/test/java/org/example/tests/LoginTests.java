package org.example.tests;

import org.example.pages.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Locale;
import java.util.stream.Stream;

public class LoginTests extends BaseUiTestForSelenium {
    private static final String EXISTED_LOGIN = "testtest";
    private static final String EXISTED_PASSWORD = "correctpassword";
    private static final String UNEXISTED_LOGIN = "testlogintest";
    private static final String BAD_PASSWORD = "badpassword";

    private LoginPage loginPage = new LoginPage(getDriver());

    @Override
    protected Locale browserLocale() {
        return Locale.US;
    }

    private static Stream<Arguments> argumentsLoginsAndPasswords() {
        return Stream.of(
                Arguments.of(EXISTED_LOGIN, EXISTED_PASSWORD,
                        ""),
                Arguments.of(UNEXISTED_LOGIN, BAD_PASSWORD,
                        "No such account with this username. It may have been deleted or does not exist."),
                Arguments.of(EXISTED_LOGIN, BAD_PASSWORD,
                        "Incorrect password"),
                Arguments.of("", "",
                        "You did not enter an e-mail address."),
                Arguments.of(EXISTED_LOGIN, "",
                        "Enter password"));
    }

    @ParameterizedTest(name = "текст ошибки: [{2}]")
    @MethodSource("argumentsLoginsAndPasswords")
    @DisplayName("Проверка входа с различными вариантами логина и пароля")
    public void clickLoginButtonTest(String login, String password, String errorMessage) {
        loginPage = new LoginPage(getDriver())
                .open()
                .login(login, password);

        Assertions.assertEquals(errorMessage, loginPage.getErrorMessage(),
                "Ожидаемый результат системы на логин и пароль"
                        + "[" + login + ", " + password + "]"
                        + " отличается от фактического");
    }
}
