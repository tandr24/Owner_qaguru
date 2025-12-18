import com.codeborne.selenide.Configuration;
import config.WebConfig;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.AfterAll;

import org.junit.jupiter.api.BeforeAll;


import static com.codeborne.selenide.Selenide.closeWebDriver;


public class TestBase {
    private static final WebConfig config = ConfigFactory.create(
            WebConfig.class, System.getProperties()
    );

    public static WebConfig config() {
        return config;
    }

    @BeforeAll
    static void setupConfiguration() {
        Configuration.browser = config.browser();
        Configuration.browserVersion = config.version();
        Configuration.baseUrl = "https://github.com";
        Configuration.pageLoadStrategy = "eager";
        if (config.isRemote()) {
            Configuration.remote = config.remoteUrl();
        }
    }

    @AfterAll
    static void tearDown() {
        closeWebDriver();
    }
}
