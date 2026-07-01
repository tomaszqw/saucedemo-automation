package pl.tomaszqw.steps;

import io.cucumber.java.en.When;

public class MenuSteps {

    private final TestContext context;

    public MenuSteps(TestContext context) {
        this.context = context;
    }

    @When("User logs out of the application")
    public void userLogsOutOfTheApplication() {
        context.getMainPage().getMenu().logout();
    }
}
