package pl.tomaszqw.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;

public class ProductDetailsPage extends BaseApplicationPage {

    @FindBy(id = "back-to-products")
    private WebElement backToMainPageButton;

    public ProductDetailsPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void clickBackToMainPageButton() {
        waitClickable(backToMainPageButton).click();
    }
}
