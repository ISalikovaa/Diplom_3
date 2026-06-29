package helpers;

import io.github.bonigarcia.wdm.WebDriverManager;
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

        String majorVersion = detectYandexMajorVersion(yandexBinaryPath);
        String driverVersion;
        switch (majorVersion != null ? majorVersion : "148") {
            case "148":
                driverVersion = "148.0.6132.0";
                break;
            default:
                driverVersion = majorVersion != null ? majorVersion : "148";
                break;
        }

        WebDriverManager wdm = WebDriverManager.chromedriver().driverVersion(driverVersion);
        wdm.setup();
        String driverPath = wdm.getDownloadedDriverPath();
        if (driverPath == null) {
            throw new RuntimeException("Не удалось скачать ChromeDriver версии " + driverVersion);
        }

        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(new File(driverPath))
                .build();

        ChromeOptions options = new ChromeOptions();
        options.setBinary(yandexBinaryPath);
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-extensions");

        return new ChromeDriver(service, options);
    }

    private static String detectYandexMajorVersion(String binaryPath) {
        if (binaryPath == null) {
            return null;
        }
        try {
            ProcessBuilder pb = new ProcessBuilder("powershell", "-Command",
                    "(Get-Item '" + binaryPath + "').VersionInfo.ProductVersion");
            pb.redirectErrorStream(true);
            Process process = pb.start();
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(process.getInputStream()));
            String line = reader.readLine();
            process.waitFor();

            if (line != null && !line.trim().isEmpty()) {
                String version = line.trim();
                int dotIndex = version.indexOf('.');
                return dotIndex > 0 ? version.substring(0, dotIndex) : version;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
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