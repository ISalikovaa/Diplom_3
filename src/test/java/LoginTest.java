import base.BaseTest;
import helpers.User;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pageObject.ForgotPasswordPage;
import pageObject.LoginPage;
import pageObject.MainPage;
import pageObject.RegistrationPage;

import java.util.stream.Stream;

import static constants.Constants.BROWSER_CHROME;
import static constants.Constants.BROWSER_YANDEX;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Вход")
public class LoginTest extends BaseTest {

    private User user;

    static Stream<Arguments> browserProvider() {
        return Stream.of(
                Arguments.of(BROWSER_CHROME),
                Arguments.of(BROWSER_YANDEX)
        );
    }

    private void createUser() {
        user = User.random();
        accessToken = apiClient.createUserAndGetToken(user);
    }

    @ParameterizedTest(name = "Вход через кнопку на главной — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Вход через кнопку на главной странице")
    @DisplayName("Вход через кнопку 'Войти в аккаунт'")
    void testLoginViaMainButton(String browser) {
        initDriver(browser);
        createUser();

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickLoginToAccountButton();
        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }

    @ParameterizedTest(name = "Вход через Личный кабинет — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Вход через Личный кабинет")
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    void testLoginViaPersonalAccount(String browser) {
        initDriver(browser);
        createUser();

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickPersonalAccountLink();
        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }

    @ParameterizedTest(name = "Вход через форму регистрации — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Вход через форму регистрации")
    @DisplayName("Вход через ссылку 'Войти' на странице регистрации")
    void testLoginViaRegistrationForm(String browser) {
        initDriver(browser);
        createUser();

        RegistrationPage registrationPage = new RegistrationPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        registrationPage.open();
        registrationPage.clickLoginLink();
        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }

    @ParameterizedTest(name = "Вход через форму восстановления пароля — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Вход через форму восстановления пароля")
    @DisplayName("Вход через ссылку 'Войти' на странице восстановления пароля")
    void testLoginViaForgotPasswordForm(String browser) {
        initDriver(browser);
        createUser();

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();
        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После входа должна отображаться кнопка 'Оформить заказ'");
    }
}
