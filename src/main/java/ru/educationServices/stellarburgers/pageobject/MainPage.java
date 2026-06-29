package ru.educationServices.stellarburgers.pageobject;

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
    private static final By PERSONAL_ACCOUNT_LINK = By.xpath(".//p[text()='Личный кабинет']/parent::a");
    private static final By CONSTRUCTOR_LINK = By.xpath(".//p[text()='Конструктор']/parent::a");
    private static final By LOGO_LINK = By.xpath(".//div[contains(@class,'App_logo')]/parent::a");
    private static final By BUNS_TAB = By.xpath(".//span[text()='Булки']/parent::div");
    private static final By SAUCES_TAB = By.xpath(".//span[text()='Соусы']/parent::div");
    private static final By FILLINGS_TAB = By.xpath(".//span[text()='Начинки']/parent::div");
    private static final By ORDER_BUTTON = By.xpath(".//button[text()='Оформить заказ']");
    private static final By CURRENT_TAB = By.xpath(".//div[contains(@class,'tab_tab_type_current')]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open main page")
    public MainPage open() {
        driver.get(URL);
        waitForPageLoad();
        return this;
    }

    @Step("Click 'Login to account' button")
    public void clickLoginToAccountButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGIN_TO_ACCOUNT_BUTTON));
        driver.findElement(LOGIN_TO_ACCOUNT_BUTTON).click();
    }

    @Step("Click 'Personal account' link")
    public void clickPersonalAccountLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(PERSONAL_ACCOUNT_LINK));
        driver.findElement(PERSONAL_ACCOUNT_LINK).click();
    }

    @Step("Click 'Constructor' link")
    public void clickConstructorLink() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(CONSTRUCTOR_LINK));
        driver.findElement(CONSTRUCTOR_LINK).click();
    }

    @Step("Click Stellar Burgers logo")
    public void clickLogo() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(LOGO_LINK));
        driver.findElement(LOGO_LINK).click();
    }

    @Step("Click 'Buns' tab")
    public void clickBunsTab() {
        driver.findElement(BUNS_TAB).click();
    }

    @Step("Click 'Sauces' tab")
    public void clickSaucesTab() {
        driver.findElement(SAUCES_TAB).click();
    }

    @Step("Click 'Fillings' tab")
    public void clickFillingsTab() {
        driver.findElement(FILLINGS_TAB).click();
    }

    @Step("Check if 'Order' button is displayed")
    public boolean isOrderButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(ORDER_BUTTON));
        return driver.findElement(ORDER_BUTTON).isDisplayed();
    }

    @Step("Check if current tab name contains text")
    public boolean isCurrentTab(String tabName) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(CURRENT_TAB));
        return driver.findElement(CURRENT_TAB).getText().contains(tabName);
    }

    @Step("Wait for main page to load")
    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(LOGIN_TO_ACCOUNT_BUTTON),
                        ExpectedConditions.visibilityOfElementLocated(ORDER_BUTTON)
                ));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
