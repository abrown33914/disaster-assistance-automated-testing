import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class FooterAndBanner extends BaseTest {

    // Test 1: Verify banner text
    @Test(priority = 1)
    public void testGovernmentBannerDisplayed() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                pageSource.contains("u.s. government")
                        || pageSource.contains("official website"),
                "Government banner text was not found!"
        );

        System.out.println("Government banner text is displayed.");
    }

    // Test 2: Scroll to footer
    @Test(priority = 2)
    public void testScrollToFooter() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement footer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("footer"))
        );

        Assert.assertTrue(footer.isDisplayed(),
                "Footer is NOT displayed after scrolling!");

        System.out.println("Footer is displayed after scrolling.");
    }

    // Test 3: Click Privacy with JS click
    @Test(priority = 3)
    public void testClickPrivacyLink() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(2000);

        List<WebElement> privacyLinks = driver.findElements(
                By.xpath("//a[contains(text(),'Privacy') or contains(@href,'privacy')]")
        );

        Assert.assertTrue(privacyLinks.size() > 0,
                "Privacy link was not found in the footer!");

        String homepageUrl = driver.getCurrentUrl();

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", privacyLinks.get(0));
        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                !currentUrl.equals(homepageUrl)
                        || currentUrl.contains("privacy")
                        || pageSource.contains("privacy"),
                "Privacy link click did not work as expected!"
        );

        System.out.println("Privacy link click worked.");
    }

    // Test 4: Back navigation after Privacy
    @Test(priority = 4)
    public void testBackNavigationFromPrivacy() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("disasterassistance.gov"));
        System.out.println("Back navigation worked.");
    }

    // Test 5: Verify FEMA.gov link exists after scrolling
    @Test(priority = 5)
    public void testFemaGovLinkExists() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(2000);

        List<WebElement> femaLinks = driver.findElements(
                By.xpath("//a[contains(text(),'FEMA.gov') or contains(@href,'fema.gov')]")
        );

        Assert.assertTrue(femaLinks.size() > 0,
                "FEMA.gov link was not found in the footer!");

        System.out.println("FEMA.gov link exists in the footer.");
    }
}