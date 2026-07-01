import { test as setup, expect } from '@playwright/test';
import fs from 'fs';

setup('authenticate', async ({ page }) => {
    await page.goto('/');

    await page.getByPlaceholder('Username').fill('standard_user');
    await page.getByPlaceholder('Password').fill('secret_sauce');
    await page.getByRole('button', { name: 'Login' }).click();

    await expect(page).toHaveURL(/inventory.html/);

    fs.mkdirSync('playwright/.auth', { recursive: true });

    await page.context().storageState({
        path: 'playwright/.auth/user.json',
    });
});
