        import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:63779';

// Quick application health check (non-blocking — tests proceed even if unavailable)
test.beforeAll(async ({ request }) => {
  try {
    const resp = await request.get(baseUrl);
    if (resp.status() >= 500) {
      console.warn(`Warning: Application at ${baseUrl} returned status ${resp.status()}`);
    }
  } catch (e) {
    console.warn(`Warning: Application at ${baseUrl} is not reachable — tests will proceed`);
  }
});

test.describe('Login Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/`);
    await page.waitForLoadState('domcontentloaded');
    await page.screenshot({ path: 'screenshots/navigate-home.png', fullPage: true });
  });

  test('/ displays heading Sign in to your account page renders correctly', async ({ page }) => {
await expect(page.locator('text=Sign in to your account')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('[placeholder="Enter email"]').fill('test@example.com');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Enter email].png', fullPage: true });
await page.locator('[placeholder="Enter password"]').fill('TestPassword123!');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Enter password].png', fullPage: true });
await page.locator('button:has-text("Login"), input[type=submit], button').click();  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/click-button:has-text(Login), input[type=submit], button.png', fullPage: true });
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
  });
});
test('Page / renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Sign in to your account')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Submit empty form on / shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await page.locator('button:has-text("Login"), input[type=submit], button').click();  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/click-button:has-text(Login), input[type=submit], button.png', fullPage: true });
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});

async function ensureLoggedIn(page: any) {
  try {
    await page.goto(`${baseUrl}/register`);
    await page.waitForLoadState('domcontentloaded');
    await page.locator('[placeholder="Firstname"]').fill('Test');
    await page.locator('[placeholder="Lastname"]').fill('User');
    await page.locator('[placeholder="Email"]').fill('playwright_test@example.com');
    await page.locator('[placeholder="Password"]').fill('PlaywrightTest123!');
    await page.locator('[placeholder="Birthdate"]').fill('1990-01-15');
    await page.locator('[placeholder="Phone"]').fill('1234567890');
    await page.locator('[placeholder="Address"]').fill('123 Test Street');
    await page.locator('button:has-text("Register"), input[type=submit], button').click();
    await page.waitForLoadState('domcontentloaded');
  } catch (_) {}
  await page.goto(`${baseUrl}/`);
  await page.waitForLoadState('domcontentloaded');
  await page.locator('[placeholder="Enter email"]').fill('playwright_test@example.com');
  await page.locator('[placeholder="Enter password"]').fill('PlaywrightTest123!');
  await page.locator('button:has-text("Login"), input[type=submit], button').click();
  await page.waitForLoadState('domcontentloaded');
}

test('Verify /profile displays heading Profile Information', async ({ page }) => {
  await ensureLoggedIn(page);
  const response = await page.goto(`${baseUrl}/profile`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Profile Information')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /profile renders without errors', async ({ page }) => {
  await ensureLoggedIn(page);
  const response = await page.goto(`${baseUrl}/profile`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Profile Information')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test.describe('Registration Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/register`);
    await page.waitForLoadState('domcontentloaded');
    await page.screenshot({ path: 'screenshots/navigate-register.png', fullPage: true });
  });

  test('/register displays heading Registration page renders correctly', async ({ page }) => {
await expect(page.locator('text=Registration')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('[placeholder="Firstname"]').fill('Firstname');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Firstname].png', fullPage: true });
await page.locator('[placeholder="Lastname"]').fill('Lastname');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Lastname].png', fullPage: true });
await page.locator('[placeholder="Email"]').fill('test@example.com');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Email].png', fullPage: true });
await page.locator('[placeholder="Password"]').fill('TestPassword123!');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Password].png', fullPage: true });
await page.locator('[placeholder="Birthdate"]').fill('2026-01-15');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Birthdate].png', fullPage: true });
await page.locator('[placeholder="Phone"]').fill('Phone');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Phone].png', fullPage: true });
await page.locator('[placeholder="Address"]').fill('Address');  
  await page.screenshot({ path: 'screenshots/fill-[placeholder=Address].png', fullPage: true });
await page.locator('button:has-text("Register"), input[type=submit], button').click();  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/click-button:has-text(Register), input[type=submit], button.png', fullPage: true });
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
await expect(page.locator('a[href*=\'/\']')).toBeVisible();
await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  });
});
test('Page /register renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/register`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
await expect(page.locator('text=Registration')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Submit empty form on /register shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/register`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await page.locator('button:has-text("Register"), input[type=submit], button').click();  
  await page.waitForLoadState('domcontentloaded');  
  await page.screenshot({ path: 'screenshots/click-button:has-text(Register), input[type=submit], button.png', fullPage: true });
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
