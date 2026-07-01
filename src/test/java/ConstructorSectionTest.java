import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobject.MainPage;

import java.time.Duration;
import java.util.stream.Stream;

import static constants.Constants.BROWSER_CHROME;
import static constants.Constants.BROWSER_YANDEX;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Разделы конструктора")
public class ConstructorSectionTest extends BaseTest {

    static Stream<Arguments> browserProvider() {
        return Stream.of(
                Arguments.of(BROWSER_CHROME),
                Arguments.of(BROWSER_YANDEX)
        );
    }

    @ParameterizedTest(name = "Раздел 'Булки' — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Переход в раздел конструктора")
    @DisplayName("Переход в раздел 'Булки'")
    void testBunsTab(String browser) {
        initDriver(browser);

        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        boolean isActive = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> mainPage.isCurrentTab("Булки"));

        assertTrue(isActive,
                "Вкладка 'Булки' должна быть активна после нажатия");
    }

    @ParameterizedTest(name = "Раздел 'Соусы' — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Переход в раздел конструктора")
    @DisplayName("Переход в раздел 'Соусы'")
    void testSaucesTab(String browser) {
        initDriver(browser);

        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();


        boolean isActive = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> mainPage.isCurrentTab("Соусы"));

        assertTrue(isActive,
                "Вкладка 'Соусы' должна быть активна после нажатия");
    }

    @ParameterizedTest(name = "Раздел 'Начинки' — браузер: {0}")
    @MethodSource("browserProvider")
    @Story("Переход в раздел конструктора")
    @DisplayName("Переход в раздел 'Начинки'")
    void testFillingsTab(String browser) {
        initDriver(browser);

        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickFillingsTab();

        boolean isActive = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> mainPage.isCurrentTab("Начинки"));

        assertTrue(isActive,
                "Вкладка 'Начинки' должна быть активна после нажатия");
    }
}
