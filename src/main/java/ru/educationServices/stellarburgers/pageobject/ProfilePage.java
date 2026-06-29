package ru.educationServices.stellarburgers.pageobject;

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
    private static final By LOGO_LINK = By.xpath(".//div[contains(@class,'App_logo')]/parent::a");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Click 'Logout' button")
    public void clickLogoutButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGOUT_BUTTON));
        driver.findElement(LOGOUT_BUTTON).click();
    }

    @Step("Check if profile page is displayed")
    public boolean isProfileDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(PROFILE_TEXT));
            return driver.findElement(PROFILE_TEXT).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Click 'Constructor' link from profile")
    public void clickConstructorLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(CONSTRUCTOR_LINK));
        driver.findElement(CONSTRUCTOR_LINK).click();
    }

    @Step("Click logo from profile")
    public void clickLogo() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGO_LINK));
        driver.findElement(LOGO_LINK).click();
    }

    @Step("Wait for profile page to load")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(PROFILE_TEXT));
    }
}
