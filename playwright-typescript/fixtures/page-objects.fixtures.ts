import { CheckoutCompletePage } from '@pages/checkout/checkout-complete.page';
import { CheckoutInformationPage } from '@pages/checkout/checkout-information.page';
import { CheckoutOverviewPage } from '@pages/checkout/checkout-overview.page';
import { LoginPage } from '@pages/login.page';
import { MainPage } from '@pages/main.page';
import { CartPage } from '@pages/cart.page';
import { test as base, Page } from '@playwright/test';
import { ProductDetailsPage } from '@pages/product-details.page';

type PageObjectFixtures = {
    loginPage: LoginPage;
    mainPage: MainPage;
    cartPage: CartPage;
    productDetailsPage: ProductDetailsPage;
    checkoutOverviewPage: CheckoutOverviewPage;
    checkoutCompletePage: CheckoutCompletePage;
    checkoutInformationPage: CheckoutInformationPage;
};

export async function loginAs(page: Page, user: string, password = 'secret_sauce'): Promise<void> {
    await base.step(`Authenticate as ${user}`, async () => {
        const loginPage = new LoginPage(page);
        await page.goto('/');
        await loginPage.login(user, password);
    });
}

export const test = base.extend<PageObjectFixtures>({
    loginPage: async ({ page }, use) => use(new LoginPage(page)),
    mainPage: async ({ page }, use) => use(new MainPage(page)),
    cartPage: async ({ page }, use) => use(new CartPage(page)),
    productDetailsPage: async ({ page }, use) => use(new ProductDetailsPage(page)),
    checkoutOverviewPage: async ({ page }, use) => use(new CheckoutOverviewPage(page)),
    checkoutCompletePage: async ({ page }, use) => use(new CheckoutCompletePage(page)),
    checkoutInformationPage: async ({ page }, use) => use(new CheckoutInformationPage(page)),
});

export { expect, Locator, Page } from '@playwright/test';
