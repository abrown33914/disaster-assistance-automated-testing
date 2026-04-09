import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WhatToExpectFlow extends BaseTest {

    // Test 1: Load What to Expect page
    @Test(priority = 1)
    public void testWhatToExpectPageLoads() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/what-to-expect");
        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("what-to-expect"),
                "What to Expect page did not load!");

        System.out.println("What to Expect page loaded.");
    }

    // Test 2: Scroll through the page
    @Test(priority = 2)
    public void testScrollWhatToExpectPage() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/what-to-expect");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 900)");
        Thread.sleep(1500);

        Assert.assertFalse(driver.getPageSource().isEmpty(),
                "Page content was empty after scrolling!");

        System.out.println("Scrolled through What to Expect page successfully.");
    }

    // Test 3: Verify page mentions Login.gov
    @Test(priority = 3)
    public void testLoginGovMentioned() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/what-to-expect");
        Thread.sleep(2000);

        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("login.gov"),
                "Login.gov was not mentioned on the page!");

        System.out.println("Login.gov is mentioned on the page.");
    }

    // Test 4: Refresh page and verify it still loads
    @Test(priority = 4)
    public void testRefreshWhatToExpectPage() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/what-to-expect");
        Thread.sleep(2000);

        driver.navigate().refresh();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("what-to-expect"),
                "What to Expect page did not reload correctly!");

        System.out.println("What to Expect page refreshed successfully.");
    }

    // Test 5: Navigate to FAQ page from What to Expect context and go back
    @Test(priority = 5)
    public void testNavigateAwayAndBack() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/what-to-expect");
        Thread.sleep(2000);

        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("what-to-expect"),
                "Back navigation to What to Expect page failed!");

        System.out.println("Back navigation to What to Expect page worked.");
    }
}