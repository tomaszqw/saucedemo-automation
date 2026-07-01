package pl.tomaszqw.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pl.tomaszqw.models.Product;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;
import pl.tomaszqw.pages.components.ProductTile;

import java.util.List;
import java.util.NoSuchElementException;

public class MainPage extends BaseApplicationPage {

    private final By PRODUCT_TILE = By.className("inventory_item_description");

    public MainPage(WebDriver webDriver) {
        super(webDriver);
    }

    public boolean isShoppingCartDisplayed() {
        return webDriver.findElement(getShoppingCart()).isDisplayed();
    }

    public boolean isMenuDisplayed() {
        return getMenu().isDisplayed();
    }

    public List<Product> getAllProducts() {
        return getAllTiles().stream()
                .map(tile -> new Product(
                        tile.getName(),
                        tile.getDescription(),
                        tile.getPrice()
                ))
                .toList();
    }

    public List<ProductTile> getAllTiles() {
        return webDriver.findElements(PRODUCT_TILE)
                .stream()
                .map(element -> new ProductTile(webDriver, element))
                .toList();
    }

    public ProductTile getTileByProductName(String productName) {
        return getAllTiles().stream()
                .filter(tile -> tile.getName().equals(productName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(productName));
    }

    public void clickAddToCartProductByName(String productName) {
        getTileByProductName(productName).clickAddToCart();
    }

    public void goToProductDetailsPage(String productName) {
        getTileByProductName(productName).goToProductDetails();
    }

    public void waitUntilLoaded() {
        wait.until(d -> getMenu().isDisplayed()
                && webDriver.findElement(getShoppingCart()).isDisplayed()
        );
    }

    public String getProductCartBadge() {
        return waitVisible(webDriver.findElement(getShoppingCartBadge())).getText();
    }

    public boolean isCartBadgeDisplayed() {
        return !webDriver.findElements(getShoppingCartBadge()).isEmpty();
    }

}
