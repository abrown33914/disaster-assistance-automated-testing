import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class HomePageContent extends BaseTest {

    // Test 1: Verify homepage loads correctly
    @Test(priority = 1)
    public void testHomepageLoads() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();
        String title = driver.getTitle().toLowerCase();

        Assert.assertTrue(currentUrl.contains("disasterassistance.gov"));
        Assert.assertTrue(title.contains("home") || title.contains("disasterassistance.gov"));

        System.out.println("Homepage loaded successfully.");
    }

    // Test 2: Verify hero banner is displayed
    @Test(priority = 2)
    public void testHeroBannerDisplayed() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement heroBanner = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-banner"))
        );

        Assert.assertTrue(heroBanner.isDisplayed(),
                "Hero banner is not displayed!");

        System.out.println("Hero banner is displayed.");
    }

    // Test 3: Scroll down to Local Resources
    @Test(priority = 3)
    public void testScrollToLocalResources() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 700)");
        Thread.sleep(1500);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement localResources = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("local-resources-row"))
        );

        Assert.assertTrue(localResources.isDisplayed(),
                "Local Resources section is not displayed after scrolling!");

        System.out.println("Local Resources section is displayed after scrolling.");
    }

    // Test 4: Scroll back to the top and verify homepage still shows header content
    @Test(priority = 4)
    public void testScrollBackToTop() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(1500);
        js.executeScript("window.scrollTo(0, 0)");
        Thread.sleep(1500);

        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                pageSource.contains("get assistance")
                        || pageSource.contains("sign in")
                        || pageSource.contains("help"),
                "Homepage top content was not visible after scrolling back to top!"
        );

        System.out.println("Homepage top content is visible after scrolling back to top.");
    }

    // Test 5: Refresh homepage and verify it reloads
    @Test(priority = 5)
    public void testHomepageRefresh() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        driver.navigate().refresh();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("disasterassistance.gov"),
                "Homepage did not reload correctly after refresh!");

        System.out.println("Homepage refreshed successfully.");
    }
}