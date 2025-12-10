package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
 
	public HomePage(WebDriver driver) {
        super(driver);
        
    }
    
	// Search box
    @FindBy(id = "search-input") // Replace with actual locator
    private WebElement searchBox;

    // Search button
    @FindBy(css = ".search-button") // Replace with actual locator
    private WebElement searchButton;

    // Click on search box (if needed)
    public void clickSearch() {
        searchBox.click();
    }

    // Enter text in search box
    public void enterSearchText(String text) {
        searchBox.clear();
        searchBox.sendKeys(text);
    }

    // Click search button
    public void clickSearchButton() {
        searchButton.click();
    } 
    // Placeholder locator — adjust as needed
    @FindBy(xpath = "//a[contains(normalize-space(),'Mens') or contains(normalize-space(),'Men')]")
    WebElement linkMens;

    public void clickMens() {
        linkMens.click();
    }
}
