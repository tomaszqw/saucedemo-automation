package pl.tomaszqw.steps;

import org.openqa.selenium.WebDriver;
import pl.tomaszqw.config.DriverFactory;
import pl.tomaszqw.pages.CartPage;
import pl.tomaszqw.pages.base_pages.BasePage;
import pl.tomaszqw.pages.checkout_pages.CheckoutCompletePage;
import pl.tomaszqw.pages.checkout_pages.CheckoutInformationPage;
import pl.tomaszqw.pages.checkout_pages.CheckoutOverviewPage;
import pl.tomaszqw.pages.LoginPage;
import pl.tomaszqw.pages.MainPage;
import pl.tomaszqw.pages.ProductDetailsPage;
import pl.tomaszqw.pages.base_pages.BaseApplicationPage;

public class TestContext {
    private WebDriver driver;

    public TestContext() {
    }

    public WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.createDriver();
        }
        return driver;
    }

    public LoginPage getLoginPage() {
        return new LoginPage(getDriver());
    }

    public MainPage getMainPage() {
        return new MainPage(getDriver());
    }

    public CartPage getCartPage() {
        return new CartPage(getDriver());
    }

    public ProductDetailsPage getProductDetailsPage() {
        return new ProductDetailsPage(getDriver());
    }

    public CheckoutInformationPage getCheckoutInformationPage() {
        return new CheckoutInformationPage(getDriver());
    }

    public CheckoutOverviewPage getCheckoutOverviewPage() {
        return new CheckoutOverviewPage(getDriver());
    }

    public CheckoutCompletePage getCheckoutCompletePage() {
        return new CheckoutCompletePage(getDriver());
    }

    public BaseApplicationPage getAnyApplicationPage() {
        return new BaseApplicationPage(getDriver());
    }

    public BasePage getAnyPage() {
        return new BasePage(getDriver());
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
