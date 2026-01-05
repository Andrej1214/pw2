package org.pavlov.learn.tests;

import com.google.common.collect.ImmutableMap;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.qameta.allure.Attachment;
import lombok.SneakyThrows;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.pavlov.learn.pages.BasePage;
import org.pavlov.learn.pages.LoginPage;
import org.pavlov.learn.utils.BasePageFactory;
import org.pavlov.learn.utils.BrowserManager;

import java.util.Optional;
import java.nio.file.Paths;
import java.nio.file.Files;

import static org.pavlov.learn.conf.ConfigurationManager.config;
import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext browserContext;
    protected Page page;
    protected LoginPage loginPage;
    private boolean needVideo;

    @RegisterExtension
    AfterTestExecutionCallback callback = context -> {
        Optional<Throwable> exception = context.getExecutionException();
        if (exception.isPresent()) {
            needVideo = true;
            captureScreenshotOnFailure();
        }
    };

    @AfterEach
    public void attach() {
        browserContext.close();
        if(config().video() && needVideo){
            captureVideo();
        }
        needVideo=false;
    }
    @BeforeEach
    public void createContext(){
        if(config().video()){
            browserContext = browser.newContext(new Browser.NewContextOptions()
                    .setRecordVideoDir(Paths.get(config().baseTestVideoPath())));
        } else {
            browserContext = browser.newContext();
        }
        page = browserContext.newPage();
        loginPage = createInstance(LoginPage.class);
    }
    @Attachment(value = "Test Vides", type = "video/webm")
    @SneakyThrows
    private byte[] captureVideo(){
        return Files.readAllBytes(page.video().path());
    }

    @Attachment(value = "Failed Tast Case Screenshot", type = "imape/png")
    private byte[] captureScreenshotOnFailure(){
        return page.screenshot();
    }
    protected <T extends BasePage> T createInstance(Class<T> basePage) {
        return BasePageFactory.createPage(page, basePage);
    }
    @BeforeAll
    public void initBrowser(){
        playwright = Playwright.create();
        browser = BrowserManager.getBrowser(playwright);

        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("Platform",System.getProperty("os.name"))
                        .put("Version",System.getProperty("os.version"))
                        .put("Browser", config().browser().toUpperCase())
                        .put("Context URL", config().baseUrl())
                        .build(),
                config().allureResultsDir() + "/"
        );
    }
    @AfterAll
    public void close(){
        browser.close();
        playwright.close();
    }
}
