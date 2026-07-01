package pl.tomaszqw.pages.base_pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class BasePage extends BasePageObject {

    public BasePage(WebDriver webDriver) {
        super(webDriver);
    }

    public String getPageTitle() {
        return webDriver.getTitle();
    }

    public void reloadPage() {
        webDriver.navigate().refresh();
        wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }

}
