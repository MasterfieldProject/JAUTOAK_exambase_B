package hu.masterfield.exam.pages;

import hu.masterfield.exam.utils.GlobalTestData;
import hu.masterfield.exam.utils.Screenshot;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.fail;

/**
 * A POM osztályok mindegyike innen örökli a lent megadott metódusokat, deklarálja a webdivert, stb., így nem kell minden POM osztályban külön megtenni.
 * */

public class BasePage {
    protected static Logger logger = LogManager.getLogger(BasePage.class);

    protected static WebDriver driver;
    protected static WebDriverWait wait;

    protected static GlobalTestData globalTestData = new GlobalTestData();
    
    public BasePage(WebDriver driver) {
        BasePage.driver = driver;
        BasePage.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded(WebElement element) {
        try {
            // return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
            return wait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(element))).isDisplayed();
        } catch (TimeoutException e) {
            fail(e);
            return false;
        }
    }

    public boolean isInteractable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element)).isEnabled();
    }

    public static void takesScreenshot() {
        Screenshot.takesScreenshot(driver);
    }

}
