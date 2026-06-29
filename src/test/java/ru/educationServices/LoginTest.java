package ru.educationServices;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import ru.educationServices.model.User;
import ru.educationServices.stellarburgers.api.UserApiClient;
import ru.educationServices.stellarburgers.driver.WebDriverFactory;
import ru.educationServices.stellarburgers.pageobject.ForgotPasswordPage;
import ru.educationServices.stellarburgers.pageobject.LoginPage;
import ru.educationServices.stellarburgers.pageobject.MainPage;
import ru.educationServices.stellarburgers.pageobject.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Login")
public class LoginTest {

    private WebDriver driver;
    private UserApiClient apiClient = new UserApiClient();
    private String accessToken;
    private User user;

    static Stream<String> browserProvider() {
        return Stream.of("chrome", "yandex");
    }

    @BeforeEach
    void setUp() {
        user = User.random();
        accessToken = apiClient.createUserAndGetToken(user);
    }

    @AfterEach
    void tearDown() {
        if (accessToken != null && !accessToken.isEmpty()) {
            apiClient.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Login via main page button")
    @DisplayName("Login via 'Login to account' button on main page")
    void testLoginViaMainButton(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickLoginToAccountButton();

        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "After login 'Order' button should be displayed");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Login via personal account")
    @DisplayName("Login via 'Personal account' button")
    void testLoginViaPersonalAccount(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickPersonalAccountLink();

        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "After login 'Order' button should be displayed");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Login via registration form")
    @DisplayName("Login via 'Login' link on registration page")
    void testLoginViaRegistrationForm(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        registrationPage.open();
        registrationPage.clickLoginLink();

        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "After login 'Order' button should be displayed");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Login via forgot password form")
    @DisplayName("Login via 'Login' link on forgot password page")
    void testLoginViaForgotPasswordForm(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();

        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue(mainPage.isOrderButtonDisplayed(),
                "After login 'Order' button should be displayed");
    }
}
