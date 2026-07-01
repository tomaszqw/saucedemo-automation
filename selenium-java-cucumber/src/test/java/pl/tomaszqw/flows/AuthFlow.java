package pl.tomaszqw.flows;

import pl.tomaszqw.steps.TestContext;

public class AuthFlow {

    private final TestContext context;
    private static final String PASSWORD = "secret_sauce";

    public AuthFlow(TestContext context) {
        this.context = context;
    }

    public void loginAs(String user) {
        context.getLoginPage().login(user, PASSWORD);
        context.getMainPage().waitUntilLoaded();
    }

    public void loginWithCredentials(String user, String password) {
        context.getLoginPage().login(user, password);
    }
}
