package ru.educationServices.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {

    private static final String URL = "https://qa-stellarburgers.education-services.ru/register";
    private final WebDriver driver;

    private static final By NAME_INPUT = By.xpath(".//label[text()='Имя']/following-sibling::input");
    private static final By EMAIL_INPUT = By.xpath(".//label[text()='Email']/following-sibling::input");
    private static final By PASSWORD_INPUT = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private static final By REGISTER_BUTTON = By.xpath(".//button[text()='Зарегистрироваться']");
    private static final By LOGIN_LINK = By.xpath(".//a[text()='Войти']");
    private static final By PASSWORD_ERROR = By.xpath(".//p[text()='Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open registration page")
    public RegistrationPage open() {
        driver.get(URL);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(REGISTER_BUTTON));
        return this;
    }

    @Step("Set name: {name}")
    public RegistrationPage setName(String name) {
        driver.findElement(NAME_INPUT).clear();
        driver.findElement(NAME_INPUT).sendKeys(name);
        return this;
    }

    @Step("Set email: {email}")
    public RegistrationPage setEmail(String email) {
        driver.findElement(EMAIL_INPUT).clear();
        driver.findElement(EMAIL_INPUT).sendKeys(email);
        return this;
    }

    @Step("Set password")
    public RegistrationPage setPassword(String password) {
        driver.findElement(PASSWORD_INPUT).clear();
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        return this;
    }

    @Step("Click 'Register' button")
    public void clickRegisterButton() {
        driver.findElement(REGISTER_BUTTON).click();
    }

    @Step("Click 'Login' link on registration page")
    public void clickLoginLink() {
        driver.findElement(LOGIN_LINK).click();
    }

    @Step("Register with name, email and password")
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Check if password error is displayed")
    public boolean isPasswordErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_ERROR));
            return driver.findElement(PASSWORD_ERROR).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Wait for registration page to load")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(REGISTER_BUTTON));
    }
}
