package ru.educationServices.stellarburgers.driver;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WebDriverFactory {

    @Step("Create WebDriver for browser: {browser}")
    public static WebDriver createDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "yandex":
                return createYandexDriver();
            case "chrome":
            default:
                return createChromeDriver();
        }
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        ChromeOptions options = new ChromeOptions();
        String yandexBinaryPath = findYandexBinary();
        if (yandexBinaryPath != null) {
            options.setBinary(yandexBinaryPath);
        }
        return new ChromeDriver(options);
    }

    private static String findYandexBinary() {
        String localAppData = System.getenv("LOCALAPPDATA");
        String[] possiblePaths = {
                localAppData + "\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe"
        };
        for (String path : possiblePaths) {
            java.io.File file = new java.io.File(path);
            if (file.exists()) {
                return path;
            }
        }
        return null;
    }
}
