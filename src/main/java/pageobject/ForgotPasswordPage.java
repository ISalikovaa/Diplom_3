package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    private static final String URL = "https://qa-stellarburgers.education-services.ru/forgot-password";
    private final WebDriver driver;

    private static final By EMAIL_INPUT = By.xpath(".//label[text()='Email']/following-sibling::input");
    private static final By RECOVER_BUTTON = By.xpath(".//button[text()='Восстановить']");
    private static final By LOGIN_LINK = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        driver.get(URL);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(RECOVER_BUTTON));
        return this;
    }

    @Step("Нажать ссылку 'Войти' на странице восстановления пароля")
    public void clickLoginLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGIN_LINK));
        driver.findElement(LOGIN_LINK).click();
    }

    @Step("Дождаться загрузки страницы восстановления пароля")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(RECOVER_BUTTON));
    }
}
