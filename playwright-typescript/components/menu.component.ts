import { Locator, Page } from '@playwright/test';

export class MenuComponent {
    readonly showButton: Locator;
    readonly closeButton: Locator;
    readonly resetAppStateLink: Locator;
    readonly logoutLink: Locator;

    constructor(page: Page) {
        this.showButton = page.getByRole('button', { name: 'Open Menu' });
        this.closeButton = page.getByRole('button', { name: 'Close Menu' });
        this.resetAppStateLink = page.locator('[data-test="reset-sidebar-link"]');
        this.logoutLink = page.locator('[data-test="logout-sidebar-link"]');
    }
}
