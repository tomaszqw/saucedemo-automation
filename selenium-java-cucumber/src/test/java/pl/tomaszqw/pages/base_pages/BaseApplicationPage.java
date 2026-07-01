package pl.tomaszqw.pages.base_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pl.tomaszqw.pages.components.MenuComponent;

public class BaseApplicationPage extends BasePage {

    private final By SHOPPING_CART = By.className("shopping_cart_link");
    private final By SHOPPING_CART_BADGE = By.className("shopping_cart_badge");

    protected MenuComponent menu;

    public BaseApplicationPage(WebDriver webDriver) {
        super(webDriver);
        this.menu = new MenuComponent(webDriver);
    }

    public MenuComponent getMenu() {
        return menu;
    }

    public void goToCartPage() {
        waitVisible(webDriver.findElement(SHOPPING_CART)).click();
    }

    public By getShoppingCart() {
        return SHOPPING_CART;
    }

    public By getShoppingCartBadge() {
        return SHOPPING_CART_BADGE;
    }

}
