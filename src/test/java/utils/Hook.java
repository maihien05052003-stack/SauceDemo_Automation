
package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class Hook {

    protected WebDriver driver;

    // Open browser before each test case
    @BeforeMethod
    public void setUp() {

        String browser = ConfigReader
                .getProperty("browser");

        if (browser == null) {
            browser = "chrome";
        }

        switch (browser.toLowerCase()) {

            case "chrome":
                ChromeOptions options = new ChromeOptions();
                options.addArguments(
                        "--disable-features=PasswordLeakDetection"
                );

                driver = new ChromeDriver(options);
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }

        // Maximize browser
        driver.manage().window().maximize();

        // Set implicit wait
        int implicitWait = Integer.parseInt(
                ConfigReader.getProperty("implicitWait")
        );

        driver.manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(implicitWait)
                );

        // Open website
        String url = ConfigReader.getProperty("baseUrl");
        driver.get(url);
    }

    // Close browser after each test case
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
