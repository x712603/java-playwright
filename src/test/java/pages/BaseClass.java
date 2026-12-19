package pages;
import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;

import java.nio.file.Paths;

public class BaseClass {

    protected Logger log = LogManager.getLogger(getClass());

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    public BaseClass() {}

    public Page getPage() {
        return page;
    }

    public BaseClass(Page page) {
        this.page = page;
    }

    public void setUp() {

        log.info("Beganing of setup method!");

        playwright = Playwright.create();

        browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false) // Headed - you will be able to see the browser
                        .setSlowMo(2000)
                );
// introduce playwright tracing- screenshot of our test execution -snaphot of everything while test is run

        context = browser.newContext();
        context.tracing().start( new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true));

        blockAds(); // must run BEFORE the page is created
        page = context.newPage(); // tab, created from the ad-blocking context
    }

    public void openUrl(String url) {
        page.navigate(url);
    }

    private void blockAds() {
        // 1. Abort every request that isn't to demoqa.com (ads, trackers, ad scripts)
        context.route(
                url -> !url.startsWith("https://demoqa.com/"),
                route -> route.abort()
        );

        // 2. Hide the leftover empty ad containers and the fixed banner/footer
        context.addInitScript(
                "document.addEventListener('DOMContentLoaded', () => {" +
                        "  const s = document.createElement('style');" +
                        "  s.textContent = '#fixedban, footer, #RightSide_Advertisement, " +
                        "[id^=\"google_ads\"], [id^=\"adplus\"] { display: none !important; }';" +
                        "  document.head.appendChild(s);" +
                        "});"
        );
    }




    public void tearDown(ITestResult result) {
// Log whether the test passed or failed
        if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("PASSED: " + result.getName());
        } else if (result.getStatus() == ITestResult.FAILURE) {
            log.error("FAILED: " + result.getName() + " -> " + result.getThrowable().getMessage());
        }

        if (context != null) {
            context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("traces/" + result.getName() + ".zip")));
            log.info("Trace saved: traces/" + result.getName() + ".zip");
            context.close();
        }
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        log.info("Browser closed");
    }
}