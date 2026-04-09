import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FaqPage extends BaseTest {

    // Test 1: Verify FAQ page loads
    @Test(priority = 1)
    public void testFAQPageLoads() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/help/faqs"),
                "FAQ page did not load correctly!");

        System.out.println("FAQ page loaded successfully.");
    }

    // Test 2: Scroll down and verify Common Tech Questions section is visible
    @Test(priority = 2)
    public void testCommonTechQuestionsVisible() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 300)");
        Thread.sleep(1500);

        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(pageSource.contains("common tech questions"),
                "Common Tech Questions section is NOT visible!");

        System.out.println("Common Tech Questions section is visible.");
    }

    // Test 3: Click "How do I create an account?"
    @Test(priority = 3)
    public void testClickCreateAccountFAQ() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        WebElement faqLink = driver.findElement(
                By.linkText("How do I create an account?")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", faqLink);
        Thread.sleep(2000);

        Assert.assertFalse(driver.getPageSource().isEmpty(),
                "Page became empty after clicking create account FAQ!");

        System.out.println("Clicked FAQ: How do I create an account?");
    }

    // Test 4: Click "I get errors when I try to sign in. What should I do?"
    @Test(priority = 4)
    public void testClickSignInErrorFAQ() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        WebElement faqLink = driver.findElement(
                By.linkText("I get errors when I try to sign in. What should I do?")
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", faqLink);
        Thread.sleep(2000);

        Assert.assertFalse(driver.getPageSource().isEmpty(),
                "Page became empty after clicking sign in error FAQ!");

        System.out.println("Clicked FAQ: I get errors when I try to sign in. What should I do?");
    }

    // Test 5: Refresh FAQ page and verify it still loads
    @Test(priority = 5)
    public void testFAQPageRefresh() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/help/faqs");
        Thread.sleep(2000);

        driver.navigate().refresh();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/help/faqs"),
                "FAQ page did not reload correctly!");

        System.out.println("FAQ page refreshed successfully.");
    }
}