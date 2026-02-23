package hu.masterfield.exam.testcases;

import hu.masterfield.exam.utils.ConfigData;
import hu.masterfield.exam.utils.Consts;
import hu.masterfield.exam.utils.GlobalTestData;
import hu.masterfield.exam.utils.Screenshot;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

/**
 * A teszt osztályok mindegyike innen örökli az olyan általánosan elvárt, minden teszt osztályban használandó elemeket,
 * mint a BeforeAll, AfterAll, wedriver deklaráció stb.
 * */

@ExtendWith(BaseTest.class)
public class BaseTest implements TestWatcher {

    protected static WebDriver driver = null;
    protected static WebDriverWait wait = null;
    private static ConfigData configData = new ConfigData();
    protected static GlobalTestData globalTestData = new GlobalTestData();

    protected static Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeAll
    public static void setup() throws IOException {
        logger.info("BaseTest.setup called");

        ChromeOptions options = new ChromeOptions();
        options.addArguments(configData.getProperty(Consts.CHROME_ARGS));
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        logger.info("BaseTest.setup WebDriver started");

        driver.manage().window().setSize(new Dimension(900, 900));

        String baseURL = configData.getProperty(Consts.APPLICATION_URL);
        driver.get(baseURL);
        logger.info("BaseTest.setup " + baseURL + " URL opened");
    }

    @BeforeEach
    void goToLogin() {
        driver.get(configData.getProperty(Consts.APPLICATION_URL)); // vagy base URL, ami a loginra visz
    }

    @AfterAll
    public static void cleanup() {
        logger.info("BaseTest.cleanup called");

        driver.quit();

        logger.info("BaseTest.cleanup WebDriver quit");
    }

    public static void takesScreenshot() {
        Screenshot.takesScreenshot(driver);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        TestWatcher.super.testFailed(context, cause);
        logger.error("Error occured!\nContext = " + context.getDisplayName() + "\nCause = '" + cause.getMessage() + "'");
        logger.trace("Stacktrace=" + cause.getStackTrace());
        takesScreenshot();
        Allure.addAttachment("Hiba történt!", cause.getMessage());
    }

    private String getContextInfo(ExtensionContext ctx) {
        return ctx.getDisplayName() + "\t" + ctx.getTestClass() + "\t" + ctx.getTestMethod();
    }

}
