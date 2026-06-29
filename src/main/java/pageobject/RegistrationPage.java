package pageobject;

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

    @Step("Открыть страницу регистрации")
    public RegistrationPage open() {
        driver.get(URL);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(REGISTER_BUTTON));
        return this;
    }

    @Step("Ввести имя: {name}")
    public RegistrationPage setName(String name) {
        driver.findElement(NAME_INPUT).clear();
        driver.findElement(NAME_INPUT).sendKeys(name);
        return this;
    }

    @Step("Ввести email: {email}")
    public RegistrationPage setEmail(String email) {
        driver.findElement(EMAIL_INPUT).clear();
        driver.findElement(EMAIL_INPUT).sendKeys(email);
        return this;
    }

    @Step("Ввести пароль")
    public RegistrationPage setPassword(String password) {
        driver.findElement(PASSWORD_INPUT).clear();
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        return this;
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public void clickRegisterButton() {
        driver.findElement(REGISTER_BUTTON).click();
    }

    @Step("Нажать ссылку 'Войти' на странице регистрации")
    public void clickLoginLink() {
        driver.findElement(LOGIN_LINK).click();
    }

    @Step("Зарегистрироваться с именем, email и паролем")
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Проверить отображение ошибки некорректного пароля")
    public boolean isPasswordErrorDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_ERROR));
            return driver.findElement(PASSWORD_ERROR).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Дождаться загрузки страницы регистрации")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(REGISTER_BUTTON));
    }
}
