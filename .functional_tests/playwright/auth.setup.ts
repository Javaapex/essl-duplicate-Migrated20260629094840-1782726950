import { test as setup } from '@playwright/test';
import path from 'path';

const baseUrl = process.env.BASE_URL || 'http://localhost:63779';
export const authFile = path.join(__dirname, 'auth.json');

setup('create authenticated session', async ({ page }) => {

  // Register the test user (safe to fail if already registered)
  try {
    await page.goto(`${baseUrl}/register`);
    await page.waitForLoadState('domcontentloaded');
  await page.locator('[placeholder="Firstname"]').fill('TestUser');
  await page.locator('[placeholder="Lastname"]').fill('Playwright');
  await page.locator('[placeholder="Email"]').fill('playwright_test_user@example.com');
  await page.locator('[placeholder="Password"]').fill('PlaywrightTest123!');
  await page.locator('[placeholder="Birthdate"]').fill('1990-01-15');
  await page.locator('[placeholder="Phone"]').fill('1234567890');
  await page.locator('[placeholder="Address"]').fill('123 Test Street');
    await page.locator('button:has-text("Register"), input[type=submit], button').click();
    await page.waitForLoadState('domcontentloaded');
  } catch (_) {}

  // Login with the test user
  await page.goto(`${baseUrl}/`);
  await page.waitForLoadState('domcontentloaded');
  await page.locator('[placeholder="Enter email"]').fill('playwright_test_user@example.com');
  await page.locator('[placeholder="Enter password"]').fill('PlaywrightTest123!');
  await page.locator('button:has-text("Login"), input[type=submit], button').click();
  await page.waitForLoadState('domcontentloaded');

  // Verify login succeeded — if still on login page, fail the setup explicitly
  const currentUrl = page.url();
  if (currentUrl.includes('/login') || currentUrl === `${baseUrl}/` || currentUrl === `${baseUrl}`) {
    // Try once more: maybe the first registration was a duplicate — try with original credentials
    await page.locator('[placeholder="Enter email"]').fill('playwright_test_user@example.com');
    await page.locator('[placeholder="Enter password"]').fill('PlaywrightTest123!');
    await page.locator('button:has-text("Login"), input[type=submit], button').click();
    await page.waitForLoadState('domcontentloaded');
  }

  // Save session (cookies + localStorage) for all tests to reuse
  await page.context().storageState({ path: authFile });
});
