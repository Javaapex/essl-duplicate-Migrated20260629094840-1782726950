# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Verify /profile displays heading Profile Information
- Location: functional.spec.ts:89:5

# Error details

```
Error: expect(locator).toBeVisible() failed

Locator: locator('text=Profile Information')
Expected: visible
Timeout: 5000ms
Error: element(s) not found

Call log:
  - Expect "toBeVisible" with timeout 5000ms
  - waiting for locator('text=Profile Information')

```

```yaml
- heading "Sign in to your account" [level=2]
- textbox "Enter email"
- textbox "Enter password"
- button "Login"
- paragraph:
  - text: Don't have an account?
  - link "Click here to register":
    - /url: /register
```

# Test source

```ts
  1   |         import { test, expect } from '@playwright/test';
  2   | 
  3   | const baseUrl = process.env.BASE_URL || 'http://localhost:63779';
  4   | 
  5   | // Quick application health check (non-blocking — tests proceed even if unavailable)
  6   | test.beforeAll(async ({ request }) => {
  7   |   try {
  8   |     const resp = await request.get(baseUrl);
  9   |     if (resp.status() >= 500) {
  10  |       console.warn(`Warning: Application at ${baseUrl} returned status ${resp.status()}`);
  11  |     }
  12  |   } catch (e) {
  13  |     console.warn(`Warning: Application at ${baseUrl} is not reachable — tests will proceed`);
  14  |   }
  15  | });
  16  | 
  17  | test.describe('Login Page', () => {
  18  |   test.beforeEach(async ({ page }) => {
  19  |     await page.goto(`${baseUrl}/`);
  20  |     await page.waitForLoadState('domcontentloaded');
  21  |     await page.screenshot({ path: 'screenshots/navigate-home.png', fullPage: true });
  22  |   });
  23  | 
  24  |   test('/ displays heading Sign in to your account page renders correctly', async ({ page }) => {
  25  | await expect(page.locator('text=Sign in to your account')).toBeVisible();
  26  |   });
  27  | 
  28  |   test('form submission works correctly', async ({ page }) => {
  29  | await page.locator('[placeholder="Enter email"]').fill('test@example.com');  
  30  |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Enter email].png', fullPage: true });
  31  | await page.locator('[placeholder="Enter password"]').fill('TestPassword123!');  
  32  |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Enter password].png', fullPage: true });
  33  | await page.locator('button:has-text("Login"), input[type=submit], button').click();  
  34  |   await page.waitForLoadState('domcontentloaded');  
  35  |   await page.screenshot({ path: 'screenshots/click-button:has-text(Login), input[type=submit], button.png', fullPage: true });
  36  | await expect(page.locator('text=500')).toBeHidden();
  37  | await expect(page.locator('text=Exception')).toBeHidden();
  38  |   });
  39  | });
  40  | test('Page / renders without errors', async ({ page }) => {
  41  |   const response = await page.goto(`${baseUrl}/`);  
  42  |   expect(response).not.toBeNull();  
  43  |   expect(response!.status()).toBeLessThan(500);  
  44  |   await page.waitForLoadState('domcontentloaded');  
  45  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  46  | await expect(page.locator('text=Internal Server Error')).toBeHidden();
  47  | await expect(page.locator('text=NullPointerException')).toBeHidden();
  48  | await expect(page.locator('body')).toBeVisible();
  49  | await expect(page.locator('text=Sign in to your account')).toBeVisible();
  50  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  51  | });
  52  | test('Submit empty form on / shows validation error', async ({ page }) => {
  53  |   const response = await page.goto(`${baseUrl}/`);  
  54  |   expect(response).not.toBeNull();  
  55  |   expect(response!.status()).toBeLessThan(500);  
  56  |   await page.waitForLoadState('domcontentloaded');  
  57  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  58  | await page.locator('button:has-text("Login"), input[type=submit], button').click();  
  59  |   await page.waitForLoadState('domcontentloaded');  
  60  |   await page.screenshot({ path: 'screenshots/click-button:has-text(Login), input[type=submit], button.png', fullPage: true });
  61  | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  62  | await expect(page.locator('text=NullPointerException')).toBeHidden();
  63  | await expect(page.locator('body')).toBeVisible();
  64  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  65  | });
  66  | 
  67  | async function ensureLoggedIn(page: any) {
  68  |   try {
  69  |     await page.goto(`${baseUrl}/register`);
  70  |     await page.waitForLoadState('domcontentloaded');
  71  |     await page.locator('[placeholder="Firstname"]').fill('Test');
  72  |     await page.locator('[placeholder="Lastname"]').fill('User');
  73  |     await page.locator('[placeholder="Email"]').fill('playwright_test@example.com');
  74  |     await page.locator('[placeholder="Password"]').fill('PlaywrightTest123!');
  75  |     await page.locator('[placeholder="Birthdate"]').fill('1990-01-15');
  76  |     await page.locator('[placeholder="Phone"]').fill('1234567890');
  77  |     await page.locator('[placeholder="Address"]').fill('123 Test Street');
  78  |     await page.locator('button:has-text("Register"), input[type=submit], button').click();
  79  |     await page.waitForLoadState('domcontentloaded');
  80  |   } catch (_) {}
  81  |   await page.goto(`${baseUrl}/`);
  82  |   await page.waitForLoadState('domcontentloaded');
  83  |   await page.locator('[placeholder="Enter email"]').fill('playwright_test@example.com');
  84  |   await page.locator('[placeholder="Enter password"]').fill('PlaywrightTest123!');
  85  |   await page.locator('button:has-text("Login"), input[type=submit], button').click();
  86  |   await page.waitForLoadState('domcontentloaded');
  87  | }
  88  | 
  89  | test('Verify /profile displays heading Profile Information', async ({ page }) => {
  90  |   await ensureLoggedIn(page);
  91  |   const response = await page.goto(`${baseUrl}/profile`);  
  92  |   expect(response).not.toBeNull();  
  93  |   expect(response!.status()).toBeLessThan(500);  
  94  |   await page.waitForLoadState('domcontentloaded');  
  95  |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
> 96  | await expect(page.locator('text=Profile Information')).toBeVisible();
      |                                                        ^ Error: expect(locator).toBeVisible() failed
  97  |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  98  | });
  99  | test('Page /profile renders without errors', async ({ page }) => {
  100 |   await ensureLoggedIn(page);
  101 |   const response = await page.goto(`${baseUrl}/profile`);  
  102 |   expect(response).not.toBeNull();  
  103 |   expect(response!.status()).toBeLessThan(500);  
  104 |   await page.waitForLoadState('domcontentloaded');  
  105 |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  106 | await expect(page.locator('text=Internal Server Error')).toBeHidden();
  107 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  108 | await expect(page.locator('body')).toBeVisible();
  109 | await expect(page.locator('text=Profile Information')).toBeVisible();
  110 |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  111 | });
  112 | test.describe('Registration Page', () => {
  113 |   test.beforeEach(async ({ page }) => {
  114 |     await page.goto(`${baseUrl}/register`);
  115 |     await page.waitForLoadState('domcontentloaded');
  116 |     await page.screenshot({ path: 'screenshots/navigate-register.png', fullPage: true });
  117 |   });
  118 | 
  119 |   test('/register displays heading Registration page renders correctly', async ({ page }) => {
  120 | await expect(page.locator('text=Registration')).toBeVisible();
  121 |   });
  122 | 
  123 |   test('form submission works correctly', async ({ page }) => {
  124 | await page.locator('[placeholder="Firstname"]').fill('Firstname');  
  125 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Firstname].png', fullPage: true });
  126 | await page.locator('[placeholder="Lastname"]').fill('Lastname');  
  127 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Lastname].png', fullPage: true });
  128 | await page.locator('[placeholder="Email"]').fill('test@example.com');  
  129 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Email].png', fullPage: true });
  130 | await page.locator('[placeholder="Password"]').fill('TestPassword123!');  
  131 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Password].png', fullPage: true });
  132 | await page.locator('[placeholder="Birthdate"]').fill('2026-01-15');  
  133 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Birthdate].png', fullPage: true });
  134 | await page.locator('[placeholder="Phone"]').fill('Phone');  
  135 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Phone].png', fullPage: true });
  136 | await page.locator('[placeholder="Address"]').fill('Address');  
  137 |   await page.screenshot({ path: 'screenshots/fill-[placeholder=Address].png', fullPage: true });
  138 | await page.locator('button:has-text("Register"), input[type=submit], button').click();  
  139 |   await page.waitForLoadState('domcontentloaded');  
  140 |   await page.screenshot({ path: 'screenshots/click-button:has-text(Register), input[type=submit], button.png', fullPage: true });
  141 | await expect(page.locator('text=500')).toBeHidden();
  142 | await expect(page.locator('text=Exception')).toBeHidden();
  143 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  144 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  145 |   });
  146 | });
  147 | test('Page /register renders without errors', async ({ page }) => {
  148 |   const response = await page.goto(`${baseUrl}/register`);  
  149 |   expect(response).not.toBeNull();  
  150 |   expect(response!.status()).toBeLessThan(500);  
  151 |   await page.waitForLoadState('domcontentloaded');  
  152 |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  153 | await expect(page.locator('text=Internal Server Error')).toBeHidden();
  154 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  155 | await expect(page.locator('body')).toBeVisible();
  156 | await expect(page.locator('text=Registration')).toBeVisible();
  157 |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  158 | });
  159 | test('Submit empty form on /register shows validation error', async ({ page }) => {
  160 |   const response = await page.goto(`${baseUrl}/register`);  
  161 |   expect(response).not.toBeNull();  
  162 |   expect(response!.status()).toBeLessThan(500);  
  163 |   await page.waitForLoadState('domcontentloaded');  
  164 |   await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  165 | await page.locator('button:has-text("Register"), input[type=submit], button').click();  
  166 |   await page.waitForLoadState('domcontentloaded');  
  167 |   await page.screenshot({ path: 'screenshots/click-button:has-text(Register), input[type=submit], button.png', fullPage: true });
  168 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  169 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  170 | await expect(page.locator('body')).toBeVisible();
  171 |   await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
  172 | });
  173 | 
```