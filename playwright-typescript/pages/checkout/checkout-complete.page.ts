import { Locator, Page } from '@playwright/test';
import { ApplicationPage } from '@base/application.page';

export class CheckoutCompletePage extends ApplicationPage {
    readonly completeHeader: Locator;
    readonly completeInformation: Locator;

    constructor(page: Page) {
        super(page);
        this.completeHeader = page.locator('[data-test="complete-header"]');
        this.completeInformation = page.locator('[data-test="complete-text"]');
    }
}
