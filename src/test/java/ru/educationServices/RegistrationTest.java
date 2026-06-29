package ru.educationServices;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import ru.educationServices.model.User;
import ru.educationServices.stellarburgers.api.UserApiClient;
import ru.educationServices.stellarburgers.driver.WebDriverFactory;
import ru.educationServices.stellarburgers.pageobject.LoginPage;
import ru.educationServices.stellarburgers.pageobject.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Registration")
public class RegistrationTest {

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
    @Story("Successful registration")
    @DisplayName("Successful registration with valid data")
    void testSuccessfulRegistration(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        RegistrationPage registrationPage = new RegistrationPage(driver);

        registrationPage.open()
                .register(user.getName(), user.getEmail(), user.getPassword());

        accessToken = apiClient.loginAndGetToken(user.getEmail(), user.getPassword());

        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLoginPageDisplayed(),
                "After successful registration should redirect to login page");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Registration with invalid password")
    @DisplayName("Error for password shorter than 6 characters")
    void testShortPasswordError(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        RegistrationPage registrationPage = new RegistrationPage(driver);

        User shortPasswordUser = User.randomWithPassword("12345");

        registrationPage.open()
                .register(shortPasswordUser.getName(), shortPasswordUser.getEmail(), shortPasswordUser.getPassword());

        assertTrue(registrationPage.isPasswordErrorDisplayed(),
                "Should display password error for password shorter than 6 characters");
    }
}


