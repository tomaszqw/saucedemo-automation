package pl.tomaszqw.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pl.tomaszqw.flows.AuthFlow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private final AuthFlow authFlow;
    private final TestContext context;

    public LoginSteps(TestContext context) {
        this.context = context;
        this.authFlow = new AuthFlow(context);
    }

    @Given("User go to Login Page")
    public void userIsOnLoginPage() {
        context.getLoginPage().goToLoginPage();
    }

    @When("User logs into the application")
    public void userLogsIntoTheApplication() {
        authFlow.loginAs("standard_user");
    }

    @Given("User is authenticated as {string}")
    public void userIsAuthenticatedAs(String user) {
        authFlow.loginAs(user);
    }

    @When("User logs in with credentials {string} and {string}")
    public void userLogsInWithCredentialsAnd(String login, String password) {
        authFlow.loginWithCredentials(login, password);
    }

    @Then("User should see authentication error message {string}")
    public void userShouldSeeAuthenticationErrorMessage(String errorMessage) {
        assertEquals(errorMessage, context.getLoginPage().getLoginErrorMessage());
    }

    @Then("User should be on the login page")
    public void userShouldBeOnTheLoginPage() {
        context.getLoginPage().waitUntilLoaded();
        assertEquals("Swag Labs", context.getLoginPage().getPageTitle(),
                "User is not on the Login page!");
        assertTrue(context.getLoginPage().isUsernameInputDisplayed());
        assertTrue(context.getLoginPage().isPasswordInputDisplayed());
        assertTrue(context.getLoginPage().isLoginButtonDisplayed());

        assertTrue(context.getLoginPage().haveMainPageElementsDisappeared()
                , "Menu or Shoping cat are still visible");

    }

    @Given("User initializes browser context and navigates to login page")
    public void userInitializesBrowserContextAndNavigatesToLoginPage() {
        context.getLoginPage().goToLoginPage();
    }

}
