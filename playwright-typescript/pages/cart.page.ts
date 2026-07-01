import { Locator, Page } from '@playwright/test';
import { ApplicationPage } from '@base/application.page';

export class CartPage extends ApplicationPage {
    readonly itemName: Locator;
    readonly itemDesc: Locator;
    readonly itemPrice: Locator;
    readonly itemQuantity: Locator;
    readonly checkoutButton: Locator;
    readonly cancelButton: Locator;

    constructor(page: Page) {
        super(page);
        this.itemName = page.locator('[data-test="inventory-item-name"]');
        this.itemDesc = page.locator('[data-test="inventory-item-desc"]');
        this.itemPrice = page.locator('[data-test="inventory-item-price"]');
        this.itemQuantity = page.locator('[data-test="item-quantity"]');

        this.checkoutButton = page.locator('[data-test="checkout"]');
        this.cancelButton = page.locator('[data-test="continue-shopping"]');
    }

}
