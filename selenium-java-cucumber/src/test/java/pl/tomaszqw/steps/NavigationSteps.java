package pl.tomaszqw.steps;

import io.cucumber.java.en.When;

public class NavigationSteps {

    private final TestContext context;

    public NavigationSteps(TestContext context) {
        this.context = context;
    }

    @When("User reloads the page")
    public void userReloadsThePage() {
        context.getAnyPage().reloadPage();
    }
}
