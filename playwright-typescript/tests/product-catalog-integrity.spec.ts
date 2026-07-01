import { test, expect } from '@fixtures/page-objects.fixtures';
import { EXPECTED_PRODUCTS } from '@test-data/products.data';

test.describe('Product Catalog Integrity', () => {
    test('Inventory page displays all products after login', async ({ mainPage }) => {
        await mainPage.goto();

        for (const product of EXPECTED_PRODUCTS) {
            await test.step(`Verify product: ${product.title}`, async () => {
                await expect(mainPage.getProductTiles(product.title)).toBeVisible();
                await expect(mainPage.getProductDescription(product.title)).toHaveText(product.description);
                await expect(mainPage.getProductPrice(product.title)).toHaveText(product.price);
            });
        }
    });
});
