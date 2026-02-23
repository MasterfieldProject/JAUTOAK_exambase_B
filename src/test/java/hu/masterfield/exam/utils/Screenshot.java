package hu.masterfield.exam.utils;

import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * A képernyőmentést megvalósító osztály.
 * */

public class Screenshot {

    static Logger logger = LogManager.getLogger(Screenshot.class);

    @Attachment(value = "Képernyőmentés", type = "image/png")
    public static byte[] takesScreenshot(WebDriver driver) {

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        String timestamp = dateFormat.format(new Date());

        byte[] screen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

        String screenshotFolder = Consts.SCREENSHOT_FOLDER;
        String filePath = screenshotFolder + "/DBankDemo_scr_" + timestamp + ".png";

        Path directory = Paths.get(screenshotFolder);

        try {
            if (!Files.exists(directory))
                Files.createDirectory(directory);

            logger.info("taking screenshot to " + filePath);

            FileOutputStream out = new FileOutputStream(filePath);
            out.write(screen);
            out.close();

            return screen;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
