import { Locator, Page } from '@playwright/test';
import { ApplicationPage } from '@base/application.page';

export class ProductDetailsPage extends ApplicationPage {
    readonly backToMainPageButton: Locator;

    constructor(page: Page) {
        super(page);
        this.backToMainPageButton = page.locator('[data-test="back-to-products"]');
    }
}
