package ru.educationServices;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import ru.educationServices.model.User;
import ru.educationServices.stellarburgers.api.UserApiClient;
import ru.educationServices.stellarburgers.driver.WebDriverFactory;
import ru.educationServices.stellarburgers.pageobject.LoginPage;
import ru.educationServices.stellarburgers.pageobject.MainPage;
import ru.educationServices.stellarburgers.pageobject.ProfilePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Logout")
public class LogoutTest {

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
    @Story("Logout from account")
    @DisplayName("Logout via 'Logout' button in profile")
    void testLogout(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        mainPage.open();
        mainPage.clickLoginToAccountButton();

        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        mainPage.clickPersonalAccountLink();
        profilePage.waitForPageLoad();

        profilePage.clickLogoutButton();

        assertTrue(loginPage.isLoginPageDisplayed(),
                "After logout should redirect to login page");
    }
}
