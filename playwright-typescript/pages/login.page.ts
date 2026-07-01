import { Locator, Page } from '@playwright/test';
import { BasePage } from '@base/base.page';

export class LoginPage extends BasePage {
    readonly loginInput: Locator;
    readonly passwordInput: Locator;
    readonly loginButton: Locator;
    readonly errorMessage: Locator;

    constructor(page: Page) {
        super(page);
        this.loginInput = this.page.locator('[data-test="username"]');
        this.passwordInput = this.page.locator('[data-test="password"]');
        this.loginButton = this.page.locator('[data-test="login-button"]');
        this.errorMessage = this.page.locator('[data-test="error"]');
    }

    async login(userLogin: string, userPassword: string): Promise<void> {
        await this.page.goto('/');
        await this.loginInput.fill(userLogin);
        await this.passwordInput.fill(userPassword);
        await this.loginButton.click();
    }
}
