package pl.tomaszqw.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pl.tomaszqw.pages.base_pages.BasePage;

public class LoginPage extends BasePage {

    private static final String PAGE_URL = "https://www.saucedemo.com/";

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = ".error-message-container h3")
    private WebElement errorMessage;

    private final By menuLocator = By.className("bm-menu-wrap");
    private final By shoppingCartLocator = By.className("shopping_cart_link");

    public LoginPage(WebDriver webDriver) {
        super(webDriver);
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOf(loginButton));
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
    }

    public LoginPage goToLoginPage() {
        webDriver.get(PAGE_URL);
        return (this);
    }

    public LoginPage fillLoginField(String login) {
        usernameInput.clear();
        usernameInput.sendKeys(login);
        return this;
    }

    public LoginPage fillPasswordField(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
        return this;
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public String getLoginErrorMessage() {
        return errorMessage.getText();
    }

    public void login(String user, String password) {
        fillLoginField(user)
                .fillPasswordField(password)
                .clickLoginButton();
    }

    public boolean isUsernameInputDisplayed() {
        return usernameInput.isDisplayed();
    }

    public boolean isPasswordInputDisplayed() {
        return passwordInput.isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    public boolean haveMainPageElementsDisappeared() {
        return waitInvisible(menuLocator) && waitInvisible(shoppingCartLocator);
    }
}
