import { Locator, Page } from '@playwright/test';
import { MenuComponent } from '@components/menu.component';
import { BasePage } from '@base/base.page';

export class ApplicationPage extends BasePage {
    readonly basketIcon: Locator;
    readonly menu: MenuComponent;

    constructor(page: Page) {
        super(page);
        this.basketIcon = page.locator('[data-test="shopping-cart-link"]');
        this.menu = new MenuComponent(page);
    }
}
