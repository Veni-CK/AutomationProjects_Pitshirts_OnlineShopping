package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FilterPage {

    WebDriver driver;

    public FilterPage(WebDriver driver) {
        this.driver = driver;
        
    }

    // Example: Category checkboxes
    @FindBy(css = ".filter-category input[type='checkbox']")
    private List<WebElement> categoryCheckboxes;

    // Example: Color options
    @FindBy(css = ".filter-color input[type='checkbox']")
    private List<WebElement> colorOptions;

    // Example: Price range min and max input
    @FindBy(id = "min-price")
    private WebElement minPriceInput;

    @FindBy(id = "max-price")
    private WebElement maxPriceInput;
    
 // Method to set price range
    public void setPriceRange(String from, String to) {
        // locate elements and send values
    }

    // Method to click apply filter
    public void clickApplyFilter() {
        // locate Apply button and click

    // Apply filter button
    @FindBy(css = ".apply-filter-btn")
    private WebElement applyFilterButton;

    // Methods to interact with filters

    public void selectCategory(String categoryName) {
        for (WebElement category : categoryCheckboxes) {
            if (category.getAttribute("value").equalsIgnoreCase(categoryName)) {
                if (!category.isSelected()) {
                    category.click();
                }
                break;
            }
        }
    }

    public void selectColor(String colorName) {
        for (WebElement color : colorOptions) {
            if (color.getAttribute("value").equalsIgnoreCase(colorName)) {
                if (!color.isSelected()) {
                    color.click();
                }
                break;
            }
        }
    }

    public void setPriceRange(String minPrice, String maxPrice) {
        minPriceInput.clear();
        minPriceInput.sendKeys(minPrice);
        maxPriceInput.clear();
        maxPriceInput.sendKeys(maxPrice);
    }

    public void clickApplyFilter() {
        applyFilterButton.click();
    }
}
