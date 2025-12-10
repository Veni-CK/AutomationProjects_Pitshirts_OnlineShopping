package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {
 
	public CartPage(WebDriver driver) {
        super(driver);
       
    }

    @FindBy(xpath = "//div[contains(@class,'cart-count-bubble')]")
    WebElement linkViewCartTop;

    @FindBy(css = ".cart-item, .cart-row, table.cart tr")
    public List<WebElement> cartRows;

    @FindBy(xpath = "//svg[contains(@class,'icon icon-remove')]")
    WebElement btnDelete;

    @FindBy(xpath = "//*[contains(text(),'Your cart is empty') or contains(text(),'Your shopping cart is empty')]")
    WebElement msgCartEmpty;

    public void clickViewCart() {
        try { linkViewCartTop.click(); } catch (Exception e) { /* ignore */ }
    }

    public void deleteFirstItem() {
        if (cartRows != null && !cartRows.isEmpty()) {
            btnDelete.click();
        }
    }

    public boolean isCartEmptyMessageDisplayed() {
        try { return msgCartEmpty.isDisplayed(); } catch (Exception e) { return false; }
    }
}
