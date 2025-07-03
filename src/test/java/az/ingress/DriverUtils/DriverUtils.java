package az.ingress.DriverUtils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class DriverUtils {

    public static WebDriver driver;


    @Before
    public void setupDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--incognito");
        options.addArguments("--allow-all-cookies");
        driver = new ChromeDriver(options);
    }

    @After
    public void quitDriver(Scenario scenario) {
        if (scenario.isFailed()) {
//            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
//            } catch (WebDriverException wde) {
//                System.err.println("WebDriverException while taking screenshot: " + wde.getMessage());
//            } catch (ClassCastException cce) {
//                cce.printStackTrace();
//            }
        }

        if (driver != null) {
            driver.quit();
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
