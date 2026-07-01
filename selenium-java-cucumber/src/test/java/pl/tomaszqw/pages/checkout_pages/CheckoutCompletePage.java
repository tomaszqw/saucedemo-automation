package pl.tomaszqw.pages.checkout_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;

public class CheckoutCompletePage extends BaseApplicationPage {

    @FindBy(className = "complete-header")
    private WebElement completeHeader;
    @FindBy(className = "complete-text")
    private WebElement completeInformation;

    public CheckoutCompletePage(WebDriver webDriver) {
        super(webDriver);
    }

    public String getCompleteHeaderText() {
        return waitVisible(completeHeader).getText();
    }

    public String getCompleteInformationText() {
        return waitVisible(completeInformation).getText();
    }
}
