package hu.masterfield.exam.utils;

/**
 * Ez az osztály konstansokat tartalmaz, amelyeket külső forrásból (.properties, .csv) olvasunk be.
 * */

public class Consts {
    public static final String APPLICATION_URL = "application.url";
    public static final String CONFIG_PROPERTIES = "/config.properties";
    public static final String GLOBAL_TEST_DATA_PROPERTIES = "/globalTestData.properties";
    public static final String CHROME_ARGS = "chrome.arguments";

    public static final String SCREENSHOT_FOLDER = System.getProperty("user.dir").replace('\\', '/') + "/target/screenshots";

    // Konstansok az account adatokhoz
    public static final String ACCOUNT_USERNAME = "account.username";
    public static final String ACCOUNT_PASSWORD = "account.password";
    public static final String ACCOUNT_FIRSTNAME = "account.firstname";
    public static final String ACCOUNT_LASTNAME = "account.lastname";

}
