package hu.masterfield.exam.utils;

import hu.masterfield.exam.testcases.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * A globalTestData.properties fájlból végzi az adatok kiolvasását.
 * */

public class GlobalTestData extends Properties {
    protected static Logger logger = LogManager.getLogger(GlobalTestData.class);

    public GlobalTestData() {
        InputStream is = BaseTest.class.getResourceAsStream(Consts.GLOBAL_TEST_DATA_PROPERTIES);
        try {
            load(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        logger.info(Consts.GLOBAL_TEST_DATA_PROPERTIES + " loaded");
    }
}
