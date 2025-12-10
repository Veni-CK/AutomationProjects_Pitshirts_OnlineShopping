package testCases;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.MensPage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.WaitHelper;



public class TC_001_PitShirtsFlow extends BaseClass{
	
	private static final Logger logger = LogManager.getLogger(TC_001_PitShirtsFlow.class);
	public Properties p;

    
	@Test(dataProvider = "PriceRangeData", dataProviderClass = DataProviders.class, groups = {"Sanity","Regression","Master"})
    public void pitshirtsFilterAddCart(String fromPrice, String toPrice) throws InterruptedException {
        logger.info("Starting PitShirts flow with priceFrom=" + fromPrice + " priceTo=" + toPrice);

        WebDriver driver = BaseClass.driver;
        driver.get(p.getProperty("appURL_pitshirts"));

        // Helpers & pages
        WaitHelper wait = new WaitHelper(driver, 15);
        HomePage home = new HomePage(driver);
        MensPage mens = new MensPage(driver);
        ProductListPage list = new ProductListPage(driver);
        ProductDetailsPage details = new ProductDetailsPage(driver);
        CartPage cart = new CartPage(driver);

        // 1) Click Mens
        // wait for menu (we use WebDriverWait for an element you'll verify)
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Wait for the Mens link to be present by trying to wait for visibility of productTiles as fallback
        try {
            home.clickMens();
        } catch (Exception e) {
            logger.warn("Could not click Mens directly: " + e.getMessage());
        }

        // 2) Click on Cotton Polo Pocket T Shirts (MensPage)
        Thread.sleep(1000);
        try {
            mens.clickCottonPoloPocket();
        } catch (Exception e) {
            logger.warn("Cotton Polo Pocket link not found, proceeding to product list fallback");
        }

        // 3) scroll little bit
        mens.scrollDown(300);
        Thread.sleep(800);

        // 4) verify product list displayed
        // Wait for listing product tiles
        wait.waitForAllVisibility(list.productList);
        Assert.assertTrue(list.isProductListDisplayed(), "Product list not displayed");

        // 5) click availability (expand) & 6) click Instock & 7) again click availability
        list.clickAvailabilitySection();
        Thread.sleep(600);
        list.clickInStock();
        Thread.sleep(600);
        list.clickAvailabilitySection();
        Thread.sleep(600);

        // 8-13) price filter: click price, set from & to, click again
        list.clickPriceSection();
        Thread.sleep(600);
        list.setPriceRange(fromPrice, toPrice);
        Thread.sleep(1000);
        list.clickPriceSection();
        Thread.sleep(600);

        // 14-16) size => XXL
        list.clickSizeSection();
        Thread.sleep(600);
        list.selectXXL();
        Thread.sleep(600);
        list.clickSizeSection();
        Thread.sleep(600);

        // 17-19) category -> T-shirts (click twice)
        list.clickCategoryTshirts();
        Thread.sleep(800);
        list.clickCategoryTshirts();
        Thread.sleep(800);

        // 20) click specific product (wine red) or fallback to first
        try {
            list.clickSpecificWineRedProduct();
        } catch (Exception e) {
            list.clickFirstProduct();
        }
        Thread.sleep(1000);

        // 21) add to cart
        details.clickAddToCart();
        Thread.sleep(1200);

        // 22) view my cart - try product-level notif link then top link fallback
        details.clickViewCartFromNotif();
        Thread.sleep(800);
        cart.clickViewCart();

        // wait for cart rows to be visible then delete
        wait.waitForAllVisibility(cart.cartRows);
        Thread.sleep(700);
        cart.deleteFirstItem();

        // wait until cart rows disappear
        wait.waitForInvisibilityOfAll(cart.cartRows);
        Thread.sleep(1000);

        // 24) validate cart is empty message
        boolean empty = cart.isCartEmptyMessageDisplayed();
        Assert.assertTrue(empty, "Cart empty message not displayed");

        logger.info("Finished PitShirts flow");
    }
}
