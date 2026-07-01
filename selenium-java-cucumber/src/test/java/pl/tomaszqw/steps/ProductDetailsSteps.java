package pl.tomaszqw.steps;

import io.cucumber.java.en.And;

public class ProductDetailsSteps {

    private final TestContext context;

    public ProductDetailsSteps(TestContext context) {
        this.context = context;
    }

    @And("User returns to inventory page")
    public void userReturnsToInventoryPage() {
        context.getProductDetailsPage().clickBackToMainPageButton();
    }
}
