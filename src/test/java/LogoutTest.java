import base.BaseTest;
import helpers.User;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.ProfilePage;

import java.util.stream.Stream;

import static constants.Constants.BROWSER_CHROME;
import static constants.Constants.BROWSER_YANDEX;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Выход из аккаунта")
public class LogoutTest extends BaseTest {

    static Stream<Arguments> browserProvider() {
        return Stream.of(
                Arguments.of(BROWSER_CHROME),
                Arguments.of(BROWSER_YANDEX)
        );
    }

    @ParameterizedTest(name = "Выход из аккаунта — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Выход из аккаунта")
    @DisplayName("Выход по кнопке 'Выход' в профиле")
    void testLogout(String browser) {
        initDriver(browser);
        User user = User.random();
        accessToken = apiClient.createUserAndGetToken(user);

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
                "После выхода должен быть переход на страницу входа");
    }
}
