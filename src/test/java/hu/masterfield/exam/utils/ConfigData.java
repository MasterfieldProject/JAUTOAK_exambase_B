package hu.masterfield.exam.utils;

import hu.masterfield.exam.testcases.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 *  Ez az osztály betölti a konfigurációs adatokat.
 * */

public class ConfigData extends Properties {
    protected static Logger logger = LogManager.getLogger(ConfigData.class);

    public ConfigData() {
        InputStream is = BaseTest.class.getResourceAsStream(Consts.CONFIG_PROPERTIES);
        try {
            load(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        logger.info(Consts.CONFIG_PROPERTIES + " loaded");
    }
}
