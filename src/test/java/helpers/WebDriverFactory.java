package helpers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WebDriverFactory {

    public static WebDriver getDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                return createChromeDriver();
            case "yandex":
                return createYandexDriver();
            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        String yandexBinaryPath = findYandexBinary();
        String majorVersion = detectYandexMajorVersion(yandexBinaryPath);

        if (majorVersion != null) {
            WebDriverManager.chromedriver().browserVersion(majorVersion).setup();
        } else {
            WebDriverManager.chromedriver().setup();
        }

        ChromeOptions options = new ChromeOptions();
        if (yandexBinaryPath != null) {
            options.setBinary(yandexBinaryPath);
        }
        return new ChromeDriver(options);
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
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line = reader.readLine();
            process.waitFor();

            if (line != null && !line.trim().isEmpty()) {
                Matcher matcher = Pattern.compile("^(\\d+)").matcher(line.trim());
                if (matcher.find()) {
                    return matcher.group(1);
                }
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
            java.io.File file = new java.io.File(path);
            if (file.exists()) {
                return path;
            }
        }
        return null;
    }
}
