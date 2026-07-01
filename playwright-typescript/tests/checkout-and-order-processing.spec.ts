import { test, expect } from '@fixtures/page-objects.fixtures';

const productsToBuy = ['Sauce Labs Backpack', 'Sauce Labs Bike Light'];

const expectedCompleteHeader = 'Thank you for your order!';
const expectedCompleteText = 'Your order has been dispatched, and will arrive just as fast as the pony can get there!';

test.describe('Checkout & Order Processing', () => {
    test('Complete checkout E2E with price validation', async ({
        mainPage,
        cartPage,
        checkoutInformationPage,
        checkoutOverviewPage,
        checkoutCompletePage,
    }) => {
        const [firstProduct, secondProduct] = productsToBuy;

        const firstName = 'John';
        const lastName = 'Doe';
        const postalCode = '30-347';

        const subtotal = 'Item total: $39.98';
        const tax = 'Tax: $3.20';
        const total = 'Total: $43.18';

        await mainPage.goto();

        await mainPage.getProductButton(firstProduct).click();
        await mainPage.getProductButton(secondProduct).click();

        await mainPage.basketIcon.click();
        await cartPage.checkoutButton.click();
        await checkoutInformationPage.fillCheckoutInformation(firstName, lastName, postalCode);
        expect(await checkoutOverviewPage.getCheckoutProductsNames()).toEqual(productsToBuy);
        await expect(checkoutOverviewPage.summarySubtotal).toHaveText(subtotal);
        await expect(checkoutOverviewPage.summaryTax).toHaveText(tax);
        await expect(checkoutOverviewPage.summaryTotal).toHaveText(total);
        await checkoutOverviewPage.finishButton.click();

        await expect(checkoutCompletePage.completeHeader).toHaveText(expectedCompleteHeader);
        await expect(checkoutCompletePage.completeInformation).toHaveText(expectedCompleteText);
    });
});
