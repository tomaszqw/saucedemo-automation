import { test, expect } from '@fixtures/page-objects.fixtures';

const productsToBuy = ['Sauce Labs Backpack', 'Sauce Labs Bike Light', 'Sauce Labs Bolt T-Shirt'];

test.describe('Inventory & Cart Management', () => {
    test('Add multiple products to cart and verify badge count', async ({ mainPage }) => {
        const [firstProduct, secondProduct, thirdProduct] = productsToBuy;
        await mainPage.goto();

        await expect(mainPage.getProductButton(firstProduct)).toHaveText('Add to cart');
        await expect(mainPage.getProductButton(secondProduct)).toHaveText('Add to cart');
        await expect(mainPage.getProductButton(thirdProduct)).toHaveText('Add to cart');
        await expect(mainPage.basketIcon).toHaveText('');

        await mainPage.getProductButton(firstProduct).click();
        await mainPage.getProductButton(secondProduct).click();
        await mainPage.getProductButton(thirdProduct).click();

        await expect(mainPage.getProductButton(firstProduct)).toHaveText('Remove');
        await expect(mainPage.getProductButton(secondProduct)).toHaveText('Remove');
        await expect(mainPage.getProductButton(thirdProduct)).toHaveText('Remove');

        await expect(mainPage.basketIcon).toHaveText('3');
    });

    test('Cart state retention across navigation', async ({ mainPage, productDetailsPage }) => {
        const [firstProduct, secondProduct, thirdProduct] = productsToBuy;
        await mainPage.goto();

        await mainPage.getProductButton(firstProduct).click();
        await expect(mainPage.basketIcon).toHaveText('1');
        await mainPage.openProductDetails(secondProduct);
        await productDetailsPage.backToMainPageButton.click();
        await expect(mainPage.basketIcon).toHaveText('1');
    });
});
