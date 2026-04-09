import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SearchFunctionality extends BaseTest {

    // Test 1: Verify the search bar is present
    @Test(priority = 1)
    public void testSearchBarPresent() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@type='search' or contains(@class,'search') or contains(@id,'search')]"))
        );

        Assert.assertTrue(searchBar.isDisplayed(),
                "Search bar is NOT present!");

        System.out.println("Search bar is present.");
    }

    // Test 2: Search flood and verify results page loads
    @Test(priority = 2)
    public void testSearchFlood() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='search' or contains(@class,'search') or contains(@id,'search')]"))
        );

        searchBar.clear();
        searchBar.sendKeys("flood");
        Thread.sleep(1000);
        searchBar.sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();

        Assert.assertTrue(
                currentUrl.contains("search") || currentUrl.contains("flood"),
                "Search results page did not load for flood!"
        );

        System.out.println("Flood search worked.");
    }

    // Test 3: Search hurricane and verify results page changes
    @Test(priority = 3)
    public void testSearchHurricane() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='search' or contains(@class,'search') or contains(@id,'search')]"))
        );

        searchBar.clear();
        searchBar.sendKeys("hurricane");
        Thread.sleep(1000);
        searchBar.sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        Assert.assertFalse(driver.getPageSource().isEmpty(),
                "Results page was empty after hurricane search!");

        System.out.println("Hurricane search worked.");
    }

    // Test 4: Search disaster and verify URL changes
    @Test(priority = 4)
    public void testSearchDisaster() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        String homepageUrl = driver.getCurrentUrl();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='search' or contains(@class,'search') or contains(@id,'search')]"))
        );

        searchBar.clear();
        searchBar.sendKeys("disaster");
        Thread.sleep(1000);
        searchBar.sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        String newUrl = driver.getCurrentUrl();

        Assert.assertNotEquals(newUrl, homepageUrl,
                "Search did not change the URL!");

        System.out.println("Search changed the URL successfully.");
    }

    // Test 5: Submit an empty search and verify site does not crash
    @Test(priority = 5)
    public void testEmptySearch() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='search' or contains(@class,'search') or contains(@id,'search')]"))
        );

        searchBar.clear();
        Thread.sleep(1000);
        searchBar.sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        Assert.assertFalse(driver.getPageSource().isEmpty(),
                "Page crashed after empty search!");

        System.out.println("Empty search did not crash the site.");
    }
}