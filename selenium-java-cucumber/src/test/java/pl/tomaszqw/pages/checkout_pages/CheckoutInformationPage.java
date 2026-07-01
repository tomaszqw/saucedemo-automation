package pl.tomaszqw.pages.checkout_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;

public class CheckoutInformationPage extends BaseApplicationPage {

    @FindBy(id = "first-name")
    private WebElement firstNameInput;
    @FindBy(id = "last-name")
    private WebElement lastNameInput;
    @FindBy(id = "postal-code")
    private WebElement zipInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutInformationPage fillFirstName(String firstName) {
        waitVisible(firstNameInput).clear();
        firstNameInput.sendKeys(firstName);
        return this;
    }

    public CheckoutInformationPage fillLastName(String lastName) {
        waitVisible(lastNameInput).clear();
        lastNameInput.sendKeys(lastName);
        return this;
    }

    public CheckoutInformationPage fillZip(String zip) {
        waitVisible(zipInput).clear();
        zipInput.sendKeys(zip);
        return this;
    }

    public void clickContinueButton() {
        waitClickable(continueButton).click();
    }


}
