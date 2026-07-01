import { test, expect } from '@fixtures/page-objects.fixtures';
import { USERS } from '@test-data/users.data';

test.use({ storageState: { cookies: [], origins: [] } });

const loginFailuresCases = [
    {
        username: 'invalid_user',
        password: 'secret_sauce',
        errorMessage: 'Epic sadface: Username and password do not match any user in this service',
    },
    {
        username: 'standard_user',
        password: 'wrong_pass',
        errorMessage: 'Epic sadface: Username and password do not match any user in this service',
    },
];

test.describe('User Authentication', () => {
    test('Successful login as standard user', async ({ loginPage, mainPage }) => {
        const expectedTitle = 'Products';

        await loginPage.login(USERS.standard.username, USERS.standard.password);

        await expect(mainPage.pageTitle).toHaveText(expectedTitle);
        await expect(mainPage.menu.showButton).toBeVisible();
        await expect(mainPage.basketIcon).toBeVisible();
    });

    for (const data of loginFailuresCases) {
        test(`Invalid login should show error (user: ${data.username})`, async ({ loginPage }) => {
            await loginPage.login(data.username, data.password);

            const errorContainer = loginPage.errorMessage;
            await expect(errorContainer).toHaveText(data.errorMessage);
        });
    }

    test('Login failure for locked out user', async ({ loginPage }) => {
        const errorMessage = 'Epic sadface: Sorry, this user has been locked out.';

        await loginPage.login(USERS.locked.username, USERS.locked.password);

        const errorContainer = loginPage.errorMessage;
        await expect(errorContainer).toHaveText(errorMessage);
    });
});

test.describe('Session Management', () => {
    test('Logout from application', async ({ loginPage, mainPage }) => {
        const expectedTitle = 'Products';

        await loginPage.login(USERS.standard.username, USERS.standard.password);

        await expect(mainPage.pageTitle).toHaveText(expectedTitle);
        await expect(mainPage.menu.showButton).toBeVisible();
        await expect(mainPage.basketIcon).toBeVisible();

        await mainPage.menu.showButton.click();
        await mainPage.menu.logoutLink.click();

        await expect(loginPage.loginInput).toBeVisible();
        await expect(loginPage.passwordInput).toBeVisible();
        await expect(loginPage.loginButton).toBeVisible();

        await expect(mainPage.menu.showButton).not.toBeVisible();
        await expect(mainPage.basketIcon).not.toBeVisible();
    });
});
