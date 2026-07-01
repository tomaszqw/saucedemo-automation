import { Locator, Page } from '@playwright/test';
import { ApplicationPage } from '@base/application.page';

export class MainPage extends ApplicationPage {
    readonly productItem: Locator;
    private readonly nameSelectorStr = '[data-test="inventory-item-name"]';

    private readonly descSelectorStr = '[data-test="inventory-item-desc"]';
    private readonly priceSelectorStr = '[data-test="inventory-item-price"]';

    constructor(page: Page) {
        super(page);
        this.productItem = page.locator('[data-test="inventory-item"]');
    }

    async goto() {
        await this.page.goto('/inventory.html');
    }

    async openProductDetails(productName: string): Promise<void> {
        await this.getProductTiles(productName).locator(this.nameSelectorStr).first().click();
    }

    getProductTiles(productName: string): Locator {
        return this.productItem.filter({
            has: this.page.locator(this.nameSelectorStr, { hasText: productName }),
        });
    }

    getProductButton(productName: string): Locator {
        return this.getProductTiles(productName).locator('button');
    }

    getProductDescription(productName: string): Locator {
        return this.getProductTiles(productName).locator(this.descSelectorStr);
    }

    getProductPrice(productName: string): Locator {
        return this.getProductTiles(productName).locator(this.priceSelectorStr);
    }
}
