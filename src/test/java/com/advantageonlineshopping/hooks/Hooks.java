package com.advantageonlineshopping.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Hooks {

    public static WebDriver driver;
    public static Properties config;

    static {
        config = new Properties();
        try (FileInputStream fis = new FileInputStream(
                "src/test/resources/com/advantageonlineshopping/config.properties")) {
            config.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static String getProperty(String key) {
        return config.getProperty(key);
    }

    @Before
    public void setUp() {
        String browser = config.getProperty("browser", "chrome").toLowerCase();
        int implicitWait = Integer.parseInt(config.getProperty("implicit.wait", "10"));

        switch (browser) {
            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                driver = new EdgeDriver(edgeOptions);
            }
            default -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                // Remove --headless if you want to see the browser
                chromeOptions.addArguments("--headless=new");
                // chromeOptions.addArguments("--start-maximized");
                // chromeOptions.addArguments("--disable-notifications");
                // Fixes potential sandbox display issues on some Windows systems
                // chromeOptions.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(chromeOptions);
            }
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().window().maximize();
        driver.get(config.getProperty("base.url"));
    }

    @After
    public void tearDown(Scenario scenario) {
        // Take screenshot on failure and embed in report
        if (scenario.isFailed() && driver != null) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot on failure");
        }
        if (driver != null) {
            try {
            // Pause for 3 seconds at the end of the test so I can see the final state
            Thread.sleep(3000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            driver.quit();
        }
    }
}