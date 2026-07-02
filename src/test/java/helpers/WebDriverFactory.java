package helpers;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.File;

public class WebDriverFactory {

    public static RemoteWebDriver getDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "chrome":
                return createChromeDriver();
            case "yandex":
                return createYandexDriver();
            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browserName);
        }
    }

    private static RemoteWebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        return new ChromeDriver(options);
    }

    private static RemoteWebDriver createYandexDriver() {
        String yandexBinaryPath = findYandexBinary();

        if (yandexBinaryPath == null) {
            throw new RuntimeException("Yandex Browser не найден. Убедитесь, что он установлен.");
        }

        String projectDir = System.getProperty("user.dir");
        String driverPath = projectDir + File.separator + "drivers" + File.separator
                + "chromedriver-win64" + File.separator + "chromedriver.exe";

        File driverFile = new File(driverPath);
        if (!driverFile.exists()) {
            throw new RuntimeException("ChromeDriver не найден по пути: " + driverPath);
        }

        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(driverFile)
                .build();

        ChromeOptions options = new ChromeOptions();
        options.setBinary(yandexBinaryPath);
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-extensions");

        return new ChromeDriver(service, options);
    }

    private static String findYandexBinary() {
        String localAppData = System.getenv("LOCALAPPDATA");
        String[] possiblePaths = {
                localAppData + "\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe"
        };

        for (String path : possiblePaths) {
            if (path == null) continue;
            File file = new File(path);
            if (file.exists()) {
                return path;
            }
        }
        return null;
    }
}