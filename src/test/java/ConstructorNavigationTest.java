import base.BaseTest;
import helpers.User;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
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
@Feature("Переход в конструктор")
public class ConstructorNavigationTest extends BaseTest {

    static Stream<Arguments> browserProvider() {
        return Stream.of(
                Arguments.of(BROWSER_CHROME),
                Arguments.of(BROWSER_YANDEX)
        );
    }

    @Step("Войти и перейти в профиль")
    private void loginAndGoToProfile() {
        User user = User.random();
        accessToken = apiClient.createUserAndGetToken(user);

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

    @ParameterizedTest(name = "Переход через Конструктор — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Переход в конструктор из профиля")
    @DisplayName("Переход в конструктор по ссылке 'Конструктор'")
    void testNavigateViaConstructorLink(String browser) {
        initDriver(browser);

        loginAndGoToProfile();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickConstructorLink();

        MainPage mainPage = new MainPage(driver);
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После нажатия 'Конструктор' должна отображаться главная страница с кнопкой заказа");
    }

    @ParameterizedTest(name = "Переход через логотип — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Переход в конструктор из профиля")
    @DisplayName("Переход в конструктор по логотипу")
    void testNavigateViaLogo(String browser) {
        initDriver(browser);

        loginAndGoToProfile();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogo();

        MainPage mainPage = new MainPage(driver);
        assertTrue(mainPage.isOrderButtonDisplayed(),
                "После нажатия логотипа должна отображаться главная страница с кнопкой заказа");
    }
}
