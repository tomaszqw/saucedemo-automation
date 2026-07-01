import { Locator, Page } from '@playwright/test';
import { ApplicationPage } from '@base/application.page';

export class CheckoutOverviewPage extends ApplicationPage {
    readonly finishButton: Locator;
    readonly productItem: Locator;
    readonly productItemName: Locator;
    readonly summarySubtotal: Locator;
    readonly summaryTax: Locator;
    readonly summaryTotal: Locator;

    constructor(page: Page) {
        super(page);
        this.finishButton = page.locator('[data-test="finish"]');
        this.productItem = page.locator('[data-test="inventory-item"]');
        this.productItemName = page.locator('[data-test="inventory-item-name"]');
        this.summarySubtotal = page.locator('[data-test="subtotal-label"]');
        this.summaryTax = page.locator('[data-test="tax-label"]');
        this.summaryTotal = page.locator('[data-test="total-label"]');
    }

    async getCheckoutProductsNames(): Promise<string[]> {
        const items = await this.productItem.all();
        const namesPromises = items.map(async (item) => {
            return await item.locator(this.productItemName).innerText();
        });

        return Promise.all(namesPromises);
    }
}
