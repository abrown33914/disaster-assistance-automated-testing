import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignInAndRedirect extends BaseTest {

    private WebElement getSignInButton() {
        return driver.findElement(By.cssSelector("a.navbar-desktop-login"));
    }

    // Test 1: Verify Sign In button is visible
    @Test(priority = 1)
    public void testSignInButtonVisible() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebElement signInButton = getSignInButton();
        Assert.assertTrue(signInButton.isDisplayed(),
                "Sign In button is not visible!");

        System.out.println("Sign In button is visible.");
    }

    // Test 2: Verify Sign In href looks correct
    @Test(priority = 2)
    public void testSignInHref() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebElement signInButton = getSignInButton();
        String href = signInButton.getAttribute("href");

        Assert.assertTrue(
                href.contains("govBenefitReceiver.do")
                        || href.contains("LOGIN")
                        || href.contains("langcode=EN"),
                "Sign In href does not contain expected login path!"
        );

        System.out.println("Sign In href is correct: " + href);
    }

    // Test 3: Click Sign In and verify URL changes
    @Test(priority = 3)
    public void testClickSignInChangesUrl() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        String homepageUrl = driver.getCurrentUrl();

        WebElement signInButton = getSignInButton();
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInButton);
        Thread.sleep(3000);

        String newUrl = driver.getCurrentUrl();

        Assert.assertNotEquals(newUrl, homepageUrl,
                "Clicking Sign In did not change the URL!");

        System.out.println("Sign In changed the URL.");
    }

    // Test 4: Verify redirected page references login or account access
    @Test(priority = 4)
    public void testSignInRedirectContent() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebElement signInButton = getSignInButton();
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInButton);
        Thread.sleep(3000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();
        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                currentUrl.contains("login")
                        || currentUrl.contains("langcode=en")
                        || pageSource.contains("sign in")
                        || pageSource.contains("login")
                        || pageSource.contains("account"),
                "Redirected page does not reference login or account access!"
        );

        System.out.println("Redirected page references login or account access.");
    }

    // Test 5: Use browser back after Sign In click
    @Test(priority = 5)
    public void testBackNavigationAfterSignIn() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/");
        Thread.sleep(2000);

        WebElement signInButton = getSignInButton();
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signInButton);
        Thread.sleep(3000);

        driver.navigate().back();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("disasterassistance.gov"),
                "Back navigation after Sign In did not return to homepage!");

        System.out.println("Back navigation after Sign In returned to homepage.");
    }
}