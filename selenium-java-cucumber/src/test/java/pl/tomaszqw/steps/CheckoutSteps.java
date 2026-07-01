package pl.tomaszqw.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pl.tomaszqw.pages.checkout_pages.CheckoutOverviewPage;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckoutSteps {

    private final String expectedCompleteHeader = "Thank you for your order!";
    private final String expectedCompleteText = "Your order has been dispatched, " +
            "and will arrive just as fast as the pony can get there!";

    private final TestContext context;

    public CheckoutSteps(TestContext context) {
        this.context = context;
    }

    @And("User fills valid checkout information")
    public void userFillsValidCheckoutInformation() {
        String name = "John";
        String lastName = "Doe";
        String zip = "30-347";

        context.getCheckoutInformationPage()
                .fillFirstName(name)
                .fillLastName(lastName)
                .fillZip(zip)
                .clickContinueButton();
    }

    @Then("Checkout overview should display selected products:")
    public void checkoutOverviewShouldDisplaySelectedProducts(List<String> expectedItems) {
        assertEquals(expectedItems, context.getCheckoutOverviewPage().getCheckoutProductsNames());
    }

    @And("Order summary should match calculations:")
    public void orderSummaryShouldMatchCalculations(List<String> expectedPriceTotal) {
        CheckoutOverviewPage overviewPage = context.getCheckoutOverviewPage();

        List<String> actualPriceTotal = Stream.of(
                overviewPage.getSubtotalText(),
                overviewPage.getTaxText(),
                overviewPage.getTotalText()
        ).toList();

        assertEquals(expectedPriceTotal, actualPriceTotal);
    }

    @When("User completes order")
    public void userCompletesOrder() {
        context.getCheckoutOverviewPage().clickFinishButton();
    }

    @Then("Order confirmation page should display")
    public void orderConfirmationPageShouldDisplay() {
        assertEquals(expectedCompleteHeader, context.getCheckoutCompletePage().getCompleteHeaderText());
        assertEquals(expectedCompleteText, context.getCheckoutCompletePage().getCompleteInformationText());
    }
}
