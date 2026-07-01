package pl.tomaszqw.pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pl.tomaszqw.pages.base_pages.BasePageObject;

public class ProductTile extends BasePageObject {

    private final WebElement root;

    private static final By PRODUCT_NAME_LOCATOR = By.className("inventory_item_name");
    private static final By PRODUCT_DESC_LOCATOR = By.className("inventory_item_desc");
    private static final By PRODUCT_PRICE_LOCATOR = By.className("inventory_item_price");

    private static final By ADD_TO_CART_BUTTON = By.cssSelector("button");

    public ProductTile(WebDriver webDriver, WebElement root) {
        super(webDriver);
        this.root = root;
    }

    public String getName() {
        return root.findElement(PRODUCT_NAME_LOCATOR).getText();
    }

    public String getDescription() {
        return root.findElement(PRODUCT_DESC_LOCATOR).getText();
    }

    public String getPrice() {
        return root.findElement(PRODUCT_PRICE_LOCATOR).getText();
    }

    public void clickAddToCart() {
        waitClickable(root.findElement(ADD_TO_CART_BUTTON)).click();
    }

    public void goToProductDetails() {
        waitClickable(root.findElement(PRODUCT_NAME_LOCATOR)).click();
    }
}
