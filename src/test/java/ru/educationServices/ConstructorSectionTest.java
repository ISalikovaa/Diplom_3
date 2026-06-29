package ru.educationServices;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import ru.educationServices.stellarburgers.driver.WebDriverFactory;
import ru.educationServices.stellarburgers.pageobject.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Constructor Sections")
public class ConstructorSectionTest {

    private WebDriver driver;

    static Stream<String> browserProvider() {
        return Stream.of("chrome", "yandex");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Navigate to constructor section")
    @DisplayName("Navigate to 'Buns' section")
    void testBunsTab(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertTrue(mainPage.isCurrentTab("Булки"),
                "'Buns' tab should be active after clicking it");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Navigate to constructor section")
    @DisplayName("Navigate to 'Sauces' section")
    void testSaucesTab(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();

        assertTrue(mainPage.isCurrentTab("Соусы"),
                "'Sauces' tab should be active after clicking it");
    }

    @ParameterizedTest
    @MethodSource("browserProvider")
    @Story("Navigate to constructor section")
    @DisplayName("Navigate to 'Fillings' section")
    void testFillingsTab(String browser) {
        driver = WebDriverFactory.createDriver(browser);
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickFillingsTab();

        assertTrue(mainPage.isCurrentTab("Начинки"),
                "'Fillings' tab should be active after clicking it");
    }
}
