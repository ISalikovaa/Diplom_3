package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private static final String URL = "https://qa-stellarburgers.education-services.ru/";
    private final WebDriver driver;

    private static final By LOGIN_TO_ACCOUNT_BUTTON = By.xpath(".//button[text()='Войти в аккаунт']");
    private static final By PERSONAL_ACCOUNT_LINK = By.xpath(".//a[contains(@href,'/account')]");
    private static final By CONSTRUCTOR_LINK = By.xpath(".//a[.//*[text()='Конструктор'] or text()='Конструктор']");
    private static final By LOGO_LINK = By.xpath(".//a[@href='/']");
    private static final By BUNS_TAB = By.xpath(".//span[text()='Булки']/parent::div");
    private static final By SAUCES_TAB = By.xpath(".//span[text()='Соусы']/parent::div");
    private static final By FILLINGS_TAB = By.xpath(".//span[text()='Начинки']/parent::div");
    private static final By ORDER_BUTTON = By.xpath(".//button[text()='Оформить заказ']");
    private static final By CURRENT_TAB = By.xpath(".//div[contains(@class,'tab_tab_type_current')]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        driver.get(URL);
        waitForPageLoad();
        return this;
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    public void clickLoginToAccountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGIN_TO_ACCOUNT_BUTTON));
        driver.findElement(LOGIN_TO_ACCOUNT_BUTTON).click();
    }

    @Step("Нажать ссылку 'Личный кабинет'")
    public void clickPersonalAccountLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(PERSONAL_ACCOUNT_LINK));
        driver.findElement(PERSONAL_ACCOUNT_LINK).click();
    }

    @Step("Нажать ссылку 'Конструктор'")
    public void clickConstructorLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(CONSTRUCTOR_LINK));
        driver.findElement(CONSTRUCTOR_LINK).click();
    }

    @Step("Нажать логотип Stellar Burgers")
    public void clickLogo() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGO_LINK));
        driver.findElement(LOGO_LINK).click();
    }

    @Step("Перейти в раздел 'Булки'")
    public void clickBunsTab() {
        driver.findElement(BUNS_TAB).click();
    }

    @Step("Перейти в раздел 'Соусы'")
    public void clickSaucesTab() {
        driver.findElement(SAUCES_TAB).click();
    }

    @Step("Перейти в раздел 'Начинки'")
    public void clickFillingsTab() {
        driver.findElement(FILLINGS_TAB).click();
    }

    @Step("Проверить отображение кнопки 'Оформить заказ'")
    public boolean isOrderButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(ORDER_BUTTON));
        return driver.findElement(ORDER_BUTTON).isDisplayed();
    }

    @Step("Проверить, что активна вкладка: {tabName}")
    public boolean isCurrentTab(String tabName) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(CURRENT_TAB));
        return driver.findElement(CURRENT_TAB).getText().contains(tabName);
    }

    @Step("Дождаться загрузки главной страницы")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(LOGIN_TO_ACCOUNT_BUTTON),
                        ExpectedConditions.visibilityOfElementLocated(ORDER_BUTTON)
                ));
    }
}
