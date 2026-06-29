package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private static final String URL = "https://qa-stellarburgers.education-services.ru/login";
    private final WebDriver driver;

    private static final By EMAIL_INPUT = By.xpath(".//label[text()='Email']/following-sibling::input");
    private static final By PASSWORD_INPUT = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private static final By LOGIN_BUTTON = By.xpath(".//button[text()='Войти']");
    private static final By REGISTER_LINK = By.xpath(".//a[text()='Зарегистрироваться']");
    private static final By FORGOT_PASSWORD_LINK = By.xpath(".//a[text()='Восстановить пароль']");
    private static final By LOGIN_HEADER = By.xpath(".//h2[text()='Вход']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть страницу входа")
    public LoginPage open() {
        driver.get(URL);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(LOGIN_HEADER));
        return this;
    }

    @Step("Ввести email: {email}")
    public LoginPage setEmail(String email) {
        driver.findElement(EMAIL_INPUT).clear();
        driver.findElement(EMAIL_INPUT).sendKeys(email);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage setPassword(String password) {
        driver.findElement(PASSWORD_INPUT).clear();
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        return this;
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLoginButton() {
        driver.findElement(LOGIN_BUTTON).click();
    }

    @Step("Нажать ссылку 'Зарегистрироваться'")
    public void clickRegisterLink() {
        driver.findElement(REGISTER_LINK).click();
    }

    @Step("Нажать ссылку 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        driver.findElement(FORGOT_PASSWORD_LINK).click();
    }

    @Step("Войти с email и паролем")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Проверить отображение страницы входа")
    public boolean isLoginPageDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(LOGIN_HEADER));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Дождаться загрузки страницы входа")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(LOGIN_HEADER));
    }
}
