import { Locator, Page } from '@playwright/test';

export class BasePage {
    readonly pageTitle: Locator;

    constructor(protected readonly page: Page) {
        this.pageTitle = page.locator('[data-test="title"]');
    }

}
