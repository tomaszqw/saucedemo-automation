import { test, expect } from '@fixtures/page-objects.fixtures';

test.describe('Session Persistence & State Management', () => {
    test('Session state persistence after page reload', async ({ page, mainPage }) => {
        const product = 'Sauce Labs Backpack';
        await mainPage.goto();

        await mainPage.getProductButton(product).click();

        await expect(mainPage.getProductButton(product)).toHaveText('Remove');
        await expect(mainPage.basketIcon).toHaveText('1');

        await test.step('Reload the page', async () => {
            await page.reload({ waitUntil: 'domcontentloaded' });
        });

        await expect(mainPage.menu.showButton).toBeVisible();
        await expect(mainPage.basketIcon).toBeVisible();

        await expect(mainPage.getProductButton(product)).toHaveText('Remove');
        await expect(mainPage.basketIcon).toHaveText('1');
    });
});
