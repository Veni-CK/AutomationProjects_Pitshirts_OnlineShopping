package utilities;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitHelper {

	private WebDriver driver;
    private WebDriverWait wait;

    public WaitHelper(WebDriver driver, int seconds) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public WebElement waitForVisibility(WebElement el) {
        return wait.until(ExpectedConditions.visibilityOf(el));
    }

    public void waitForAllVisibility(List<WebElement> elements) {
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public void waitForInvisibilityOfAll(List<WebElement> elements) {
        wait.until(ExpectedConditions.invisibilityOfAllElements(elements));
    }
}
