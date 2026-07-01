package pl.tomaszqw.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;

public class CartPage extends BaseApplicationPage {

    @FindBy(id = "checkout")
    private WebElement backToMainPageButton;

    public CartPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void goToCheckoutPage() {
        waitClickable(backToMainPageButton).click();
    }
}
