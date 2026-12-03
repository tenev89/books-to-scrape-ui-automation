package project.automation.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import project.automation.utils.Browser;

import java.lang.reflect.Method;

public class BaseTest {
    private static final Logger LOG = LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup(Method method) {
        LOG.info("Starting test: {}", method.getName());
        Browser.openBrowser();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.isSuccess()) {
            LOG.info("Test passed: {}", result.getName());
        } else {
            LOG.error("Test failed: {}", result.getName(), result.getThrowable());
        }
        Browser.quit();
    }
}
