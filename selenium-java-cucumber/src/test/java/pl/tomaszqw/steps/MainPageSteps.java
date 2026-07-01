package pl.tomaszqw.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pl.tomaszqw.models.Product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

public class MainPageSteps {

    private final TestContext context;

    public MainPageSteps(TestContext context) {
        this.context = context;
    }

    @Then("User should see main page with products:")
    public void userShouldSeeMainPageWithProducts(DataTable dataTable) {
        List<Product> expected = dataTable.asLists()
                .stream()
                .skip(1)
                .map(row -> new Product(row.get(0), row.get(1), row.get(2)))
                .toList();

        List<Product> actual = context.getMainPage().getAllProducts();

        assertEquals(expected, actual);
    }

    @Then("User should see Main inventory page")
    public void userShouldSeeMainInventoryPage() {
        assertEquals("Swag Labs", context.getMainPage().getPageTitle(),
                "User is not on the Main Inventory page!");
        assertTrue(context.getMainPage().isMenuDisplayed(),
                "Main inventory page was not displayed! Burger menu component is missing.");
        assertTrue(context.getMainPage().isShoppingCartDisplayed(),
                "Shopping cart component is missing");
    }

    @And("User adds product to cart {string}")
    public void userAddsProductToCart(String productName) {
        context.getMainPage().clickAddToCartProductByName(productName);
    }

    @When("User adds products to the cart:")
    public void userAddsProductsToTheCart(DataTable dataTable) {
        List<String> productNames = dataTable.asList();
        for (String productName : productNames) {
            context.getMainPage().clickAddToCartProductByName(productName);
        }
    }

    @When("User navigates to product details page for {string}")
    public void userNavigatesToProductDetailsPageFor(String productName) {
        context.getMainPage().goToProductDetailsPage(productName);
    }

    @Then("Cart badge should display {string} items")
    public void cartBadgeShouldDisplayItems(String numberOfItems) {
        assertEquals(numberOfItems, context.getMainPage().getProductCartBadge());
    }

    @And("User has empty cart")
    public void userHasEmptyCart() {
        assertFalse(context.getMainPage().isCartBadgeDisplayed());
    }

    @When("User proceeds to checkout")
    public void userProceedsToCheckout() {
        context.getAnyApplicationPage().goToCartPage();
        context.getCartPage().goToCheckoutPage();
    }
}
