import {expect, test} from '@playwright/test';

test.beforeEach(async ({page}) => {
  await page.goto('/');
  await page.getByRole('link', {name: 'Add Students', exact: true}).click();
});

test('Submit ist nur mit ausgefülltem Namen und Email aktiv', async ({page}) => {
  const submit = page.getByRole('button', {name: 'Submit', exact: true});

  await expect(submit).toBeDisabled();
  await page.getByLabel('Name', {exact: true}).fill('Test Student');
  await expect(submit).toBeDisabled();

  await page.getByLabel('Email', {exact: true}).fill('test@example.com');
  await expect(submit).toBeEnabled();

  await page.getByLabel('Name', {exact: true}).clear();
  await expect(submit).toBeDisabled();
});

test('Student wird über das Formular gespeichert und in der Tabelle angezeigt', async ({page}) => {
  const id = Date.now();
  const name = `Playwright ${id}`;
  const email = `playwright.${id}@example.com`;

  await page.getByLabel('Name', {exact: true}).fill(name);
  await page.getByLabel('Email', {exact: true}).fill(email);
  await page.getByRole('button', {name: 'Submit', exact: true}).click();

  await expect(page).toHaveURL(/\/students$/);
  const row = page.getByRole('row').filter({
    has: page.getByRole('cell', {name, exact: true}),
  });
  await expect(row).toBeVisible();
  await expect(row.getByRole('link', {name: email, exact: true}))
    .toHaveAttribute('href', `mailto:${email}`);

  await page.reload();
  await expect(row).toBeVisible();
});
