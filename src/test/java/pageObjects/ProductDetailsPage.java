package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage extends BasePage{
  
	public ProductDetailsPage(WebDriver driver) {
        super(driver);
        
    }

    @FindBy(xpath = "//h1[normalize-space()='Pure Cotton Polo Pocket T Shirts (Wine Red)']")
    WebElement productTitle;

    @FindBy(xpath = "//span[contains(@class,'money') or contains(@class,' Rs. 350.00')]")
    WebElement productPrice;

    @FindBy(xpath = "//button[contains(.,'Add to Cart') or contains(.,'Add to cart') or contains(@class,'add-to-cart')]")
    WebElement btnAddToCart;

    @FindBy(xpath = "//a[contains(.,'View cart') or normalize-space()='View my cart (1)']")
    WebElement linkViewCart; // sometimes appears after add-to-cart notification

    public String getTitle() {
        try { return productTitle.getText(); } catch (Exception e) { return ""; }
    }

    public String getPrice() {
        try { return productPrice.getText(); } catch (Exception e) { return ""; }
    }

    public void clickAddToCart() {
        btnAddToCart.click();
    }

    public void clickViewCartFromNotif() {
        try { linkViewCart.click(); } catch (Exception e) { /* ignore */ }
    }
}
