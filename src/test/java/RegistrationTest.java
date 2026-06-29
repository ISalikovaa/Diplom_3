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
import pageobject.RegistrationPage;

import java.util.stream.Stream;

import static constants.Constants.BROWSER_CHROME;
import static constants.Constants.BROWSER_YANDEX;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Регистрация")
public class RegistrationTest extends BaseTest {

    static Stream<Arguments> browserProvider() {
        return Stream.of(
                Arguments.of(BROWSER_CHROME),
                Arguments.of(BROWSER_YANDEX)
        );
    }

    @ParameterizedTest(name = "Регистрация — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Успешная регистрация")
    @DisplayName("Успешная регистрация с валидными данными")
    void testSuccessfulRegistration(String browser) {
        initDriver(browser);

        User user = User.random();
        RegistrationPage registrationPage = new RegistrationPage(driver);

        registrationPage.open()
                .register(user.getName(), user.getEmail(), user.getPassword());

        accessToken = apiClient.loginAndGetToken(user.getEmail(), user.getPassword());

        LoginPage loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLoginPageDisplayed(),
                "После успешной регистрации должен быть переход на страницу входа");
    }

    @ParameterizedTest(name = "Ошибка короткого пароля — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Регистрация с невалидным паролем")
    @DisplayName("Ошибка при пароле короче 6 символов")
    void testShortPasswordError(String browser) {
        initDriver(browser);

        User shortPasswordUser = User.randomWithPassword("12345");
        RegistrationPage registrationPage = new RegistrationPage(driver);

        registrationPage.open()
                .register(shortPasswordUser.getName(), shortPasswordUser.getEmail(), shortPasswordUser.getPassword());

        assertTrue(registrationPage.isPasswordErrorDisplayed(),
                "Должна отображаться ошибка для пароля короче 6 символов");
    }
}
