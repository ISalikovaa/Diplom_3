package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private final WebDriver driver;

    private static final By LOGOUT_BUTTON = By.xpath(".//button[text()='Выход']");
    private static final By PROFILE_TEXT = By.xpath(".//a[text()='Профиль']");
    private static final By CONSTRUCTOR_LINK = By.xpath(".//p[text()='Конструктор']/parent::a");
    private static final By LOGO_LINK = By.xpath(".//a[@href='/']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать кнопку 'Выход'")
    public void clickLogoutButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON));
        driver.findElement(LOGOUT_BUTTON).click();
    }

    @Step("Проверить отображение страницы профиля")
    public boolean isProfileDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(PROFILE_TEXT));
            return driver.findElement(PROFILE_TEXT).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Нажать ссылку 'Конструктор' из профиля")
    public void clickConstructorLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(CONSTRUCTOR_LINK));
        driver.findElement(CONSTRUCTOR_LINK).click();
    }

    @Step("Нажать логотип из профиля")
    public void clickLogo() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGO_LINK));
        driver.findElement(LOGO_LINK).click();
    }

    @Step("Дождаться загрузки страницы профиля")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(PROFILE_TEXT));
    }
}
