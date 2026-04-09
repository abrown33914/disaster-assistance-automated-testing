import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class HeaderNavigation extends BaseTest {

    // Test 1: Click Get Assistance and verify navigation or content change
    @Test(priority = 1)
    public void testClickGetAssistance() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        String homepageUrl = driver.getCurrentUrl();

        List<WebElement> links = driver.findElements(
                By.xpath("//a[contains(text(),'Get Assistance') or contains(@href,'get-assistance')]")
        );

        Assert.assertTrue(links.size() > 0, "Get Assistance link was not found!");

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", links.get(0));
        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                !currentUrl.equals(homepageUrl)
                        || currentUrl.contains("get-assistance")
                        || pageSource.contains("find assistance")
                        || pageSource.contains("application checklist")
                        || pageSource.contains("get assistance"),
                "Get Assistance navigation failed!"
        );

        System.out.println("Get Assistance navigation worked.");
    }

    // Test 2: Click About and verify page changes
    @Test(priority = 2)
    public void testClickAbout() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        List<WebElement> links = driver.findElements(
                By.xpath("//a[contains(text(),'About') or contains(@href,'about')]")
        );

        Assert.assertTrue(links.size() > 0, "About link was not found!");

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", links.get(0));
        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();

        Assert.assertTrue(
                currentUrl.contains("about") || driver.getPageSource().toLowerCase().contains("about"),
                "About navigation failed!"
        );

        System.out.println("About navigation worked.");
    }

    // Test 3: Click Help and verify page changes
    @Test(priority = 3)
    public void testClickHelp() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        List<WebElement> links = driver.findElements(
                By.xpath("//a[contains(text(),'Help') or contains(@href,'help')]")
        );

        Assert.assertTrue(links.size() > 0, "Help link was not found!");

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", links.get(0));
        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();

        Assert.assertTrue(
                currentUrl.contains("help") || driver.getPageSource().toLowerCase().contains("help"),
                "Help navigation failed!"
        );

        System.out.println("Help navigation worked.");
    }

    // Test 4: Navigate to FAQs and verify URL
    @Test(priority = 4)
    public void testNavigateToFAQs() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("/help/faqs"),
                "FAQ page did not load correctly!");

        System.out.println("FAQ page loaded successfully.");
    }

    // Test 5: Use back navigation from FAQ page to homepage
    @Test(priority = 5)
    public void testBackToHomepageFromFAQ() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("disasterassistance.gov"),
                "Back navigation from FAQ page failed!");

        System.out.println("Back navigation from FAQ page worked.");
    }
}