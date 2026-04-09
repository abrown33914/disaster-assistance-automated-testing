import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GetAssistancePages extends BaseTest {

    private void scrollTo(int y) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, " + y + ")");
        Thread.sleep(1200);
    }

    // Test 1: Load Find Assistance page and verify questionnaire appears
    @Test(priority = 1)
    public void testFindAssistancePageLoads() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/get-assistance/find-assistance");
        Thread.sleep(2500);

        String pageSource = driver.getPageSource().toLowerCase();

        Assert.assertTrue(driver.getCurrentUrl().contains("find-assistance"));
        Assert.assertTrue(pageSource.contains("find assistance"));
        Assert.assertTrue(pageSource.contains("answer this anonymous questionnaire"));

        System.out.println("Find Assistance page loaded.");
    }

    // Test 2: Fill question 1 and question 2 with checkbox answers
    @Test(priority = 2)
    public void testFillCheckboxQuestions() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/get-assistance/find-assistance");
        Thread.sleep(2500);

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertTrue(checkboxes.size() >= 5, "Not enough checkboxes were found!");

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkboxes.get(0));
        Thread.sleep(500);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkboxes.get(3));
        Thread.sleep(500);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkboxes.get(6));
        Thread.sleep(500);

        Assert.assertTrue(checkboxes.get(0).isSelected(), "First checkbox was not selected!");
        Assert.assertTrue(checkboxes.get(3).isSelected(), "Fourth checkbox was not selected!");
        Assert.assertTrue(checkboxes.get(6).isSelected(), "Seventh checkbox was not selected!");

        System.out.println("Checkbox questions were filled successfully.");
    }

    // Test 3: Fill radio button questions and scroll through the form
    @Test(priority = 3)
    public void testFillRadioQuestions() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/get-assistance/find-assistance");
        Thread.sleep(2500);

        scrollTo(900);

        List<WebElement> radios = driver.findElements(By.cssSelector("input[type='radio']"));
        Assert.assertTrue(radios.size() >= 6, "Not enough radio buttons were found!");

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radios.get(0));
        Thread.sleep(500);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radios.get(3));
        Thread.sleep(500);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radios.get(6));
        Thread.sleep(500);

        Assert.assertTrue(radios.get(0).isSelected() || radios.get(3).isSelected() || radios.get(6).isSelected(),
                "Radio buttons were not selected correctly!");

        System.out.println("Radio button questions were filled successfully.");
    }

    // Test 4: Select a state/territory from the dropdown near question 9
    @Test(priority = 4)
    public void testSelectDropdownValue() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/get-assistance/find-assistance");
        Thread.sleep(2500);

        scrollTo(2100);

        List<WebElement> selects = driver.findElements(By.tagName("select"));
        Assert.assertTrue(selects.size() > 0, "No dropdown was found on the page!");

        Select stateDropdown = new Select(selects.get(0));

        if (stateDropdown.getOptions().size() > 1) {
            stateDropdown.selectByIndex(1);
        }

        String selectedText = stateDropdown.getFirstSelectedOption().getText();
        Assert.assertFalse(selectedText.trim().isEmpty(), "Dropdown selection did not work!");

        System.out.println("Dropdown selected successfully: " + selectedText);
    }

    // Test 5: Fill several answers, then click Clear Answers or verify results button area
    @Test(priority = 5)
    public void testClearAnswersOrResultsArea() throws InterruptedException {
        driver.get("https://www.disasterassistance.gov/get-assistance/find-assistance");
        Thread.sleep(2500);

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertTrue(checkboxes.size() > 1, "Not enough checkboxes found!");

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkboxes.get(0));
        Thread.sleep(500);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkboxes.get(1));
        Thread.sleep(500);

        scrollTo(2200);

        List<WebElement> clearButtons = driver.findElements(
                By.xpath("//*[contains(text(),'Clear Answers')]")
        );

        if (!clearButtons.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clearButtons.get(0));
            Thread.sleep(1500);

            Assert.assertFalse(checkboxes.get(0).isSelected() && checkboxes.get(1).isSelected(),
                    "Clear Answers did not affect the selected answers!");

            System.out.println("Clear Answers worked.");
        } else {
            String pageSource = driver.getPageSource().toLowerCase();

            Assert.assertTrue(
                    pageSource.contains("get 0 results") || pageSource.contains("results"),
                    "Results area was not visible near the bottom of the questionnaire!"
            );

            System.out.println("Results area is visible.");
        }
    }
}