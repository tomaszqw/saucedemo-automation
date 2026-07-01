package pl.tomaszqw.pages.checkout_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;

import java.util.List;

public class CheckoutOverviewPage extends BaseApplicationPage {

    @FindBy(id = "finish")
    private WebElement finishButton;

    private final By PRODUCT_ITEM = By.className("cart_item");
    private final By PRODUCT_ITEM_NAME = By.className("inventory_item_name");


    private final By SUMMARY_SUBTOTAL = By.className("summary_subtotal_label");
    private final By SUMMARY_TAX = By.className("summary_tax_label");
    private final By SUMMARY_TOTAL = By.className("summary_total_label");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getCheckoutProductsNames() {
        return webDriver.findElements(PRODUCT_ITEM)
                .stream()
                .map(e -> e.findElement(PRODUCT_ITEM_NAME))
                .map(WebElement::getText)
                .toList();
    }

    public String getSubtotalText() {
        return webDriver.findElement(SUMMARY_SUBTOTAL).getText();
    }

    public String getTaxText() {
        return webDriver.findElement(SUMMARY_TAX).getText();
    }

    public String getTotalText() {
        return webDriver.findElement(SUMMARY_TOTAL).getText();
    }

    public void clickFinishButton() {
        waitClickable(finishButton).click();
    }

}
