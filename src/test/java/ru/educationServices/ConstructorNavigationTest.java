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
@Feature("Constructor Navigation")
public class ConstructorNavigationTest {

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

    private void loginAndGoToProfile(WebDriver driver) {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickLoginToAccountButton();

        loginPage.waitForPageLoad();
        loginPage.login(user.getEmail(), user.getPassword());

        mainPage.clickPersonalAccountLink();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.waitForPageLoad();
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Navigate to constructor from profile")
    @DisplayName("Navigate to constructor via 'Constructor' link")
    void testNavigateViaConstructorLink(String browser) {
        driver = WebDriverFactory.createDriver(browser);

        loginAndGoToProfile(driver);

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickConstructorLink();

        MainPage mainPage = new MainPage(driver);
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "After clicking 'Constructor' should see main page with order button");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Navigate to constructor from profile")
    @DisplayName("Navigate to constructor via logo")
    void testNavigateViaLogo(String browser) {
        driver = WebDriverFactory.createDriver(browser);

        loginAndGoToProfile(driver);

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogo();

        MainPage mainPage = new MainPage(driver);
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "After clicking logo should see main page with order button");
    }
}
