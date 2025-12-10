package pageObjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductListPage extends BasePage{

	public ProductListPage(WebDriver driver) {
        super(driver);
        
    }

    @FindBy(css = ".product, .product-item, .product-thumb")
    public List<WebElement> productList;

    // inspecting Availability
    @FindBy(xpath = "//span[normalize-space()='Availability']")
    WebElement sectionAvailability;

    /*
    // in-stock checkbox within availability
    @FindBy(xpath = "//span[normalize-space()='In stock (40)']")
    WebElement checkboxInStock;*/
    
   // Dynamic locator - works even if number changes
    @FindBy(xpath = "//label[contains(.,'In stock')]/input")
    WebElement checkboxInStock;
    
    
    @FindBy(xpath = "//span[normalize-space()='Price']")
    WebElement sectionPrice;

    @FindBy(xpath = "//input[@name='filter.v.price.gte']")
    WebElement inputFrom;

    @FindBy(xpath = "//input[@name='filter.v.price.lte']")
    WebElement inputTo;

    //@FindBy(xpath = "//button[contains(.,'Apply') or contains(.,'Filter') or contains(.,'Go')]")
    //WebElement btnApplyPrice;

    @FindBy(xpath = "//span[normalize-space()='Size']")
    WebElement sectionSize;

    @FindBy(xpath = "//span[normalize-space()='XXL (40)']")
    WebElement checkboxXXL;

    @FindBy(xpath = "//span[normalize-space()='T-Shirts (2)']")
    WebElement linkCategoryTshirts;

    // specific product link (wine red) - adjust text to exact product title if needed
    @FindBy(xpath = "//a[normalize-space()='Pure Cotton Polo Pocket T Shirts (Wine Red)']")
    WebElement linkPreCottonPoloWineRed;

    // methods
    public boolean isProductListDisplayed() {
        return productList != null && !productList.isEmpty();
    }

    public void clickAvailabilitySection() {
        try { sectionAvailability.click(); } catch (Exception e) { /* ignore */ }
    }

    public void clickInStock() {
        checkboxInStock.click();
    }

    public void clickPriceSection() {
        try { sectionPrice.click(); } catch (Exception e) { /* ignore */ }
    }

    public void setPriceRange(String from, String to) {
        inputFrom.clear();
        inputFrom.sendKeys(from);
        inputTo.clear();
        inputTo.sendKeys(to);
        //try { btnApplyPrice.click(); } catch (Exception e) { /* ignore if auto-applied */ }
    }

    public void clickSizeSection() {
        try { sectionSize.click(); } catch (Exception e) { /* ignore */ }
    }

    public void selectXXL() {
        checkboxXXL.click();
    }

    public void clickCategoryTshirts() {
        try { linkCategoryTshirts.click(); } catch (Exception e) { /* ignore */ }
    }

    public void clickSpecificWineRedProduct() {
        try { linkPreCottonPoloWineRed.click(); } catch (Exception e) { /* ignore */ }
    }

    public void clickFirstProduct() {
        if (isProductListDisplayed()) productList.get(0).click();
    }

    public void scrollDown(int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0," + pixels + ")");
    }
}
