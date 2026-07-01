package pl.tomaszqw.steps;

import io.cucumber.java.After;

public class Hooks {
    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @After
    public void tearDown() {
        testContext.quitDriver();
    }
}
