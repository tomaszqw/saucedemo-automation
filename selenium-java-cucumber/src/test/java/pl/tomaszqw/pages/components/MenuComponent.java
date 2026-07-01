package pl.tomaszqw.pages.components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.tomaszqw.pages.base_pages.BasePageObject;

public class MenuComponent extends BasePageObject {

    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerMenuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public MenuComponent(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        try {
            return burgerMenuButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void openMenu() {
        waitClickable(burgerMenuButton);
        burgerMenuButton.click();
    }

    public void logout() {
        openMenu();
        waitClickable(logoutLink);
        logoutLink.click();
    }
}
