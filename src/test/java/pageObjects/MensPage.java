package pageObjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MensPage extends BasePage{
 
	public MensPage(WebDriver driver) {
        super(driver);
        
    }

    // Example: link to "Cotton Polo Pocket T Shirts" category
	@FindBy(xpath = "//a[text()=' Cotton Polo Pocket T Shirts ']")
    WebElement linkCottonPoloPocket;

    // product tiles in mens page (if any)
    @FindBy(css = ".product, .product-item, .product-thumb")
    public List<WebElement> productTiles;

    public void clickCottonPoloPocket() {
        linkCottonPoloPocket.click();
    }

    public void scrollDown(int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0," + pixels + ")");
    }
}
