import { defineConfig } from '@playwright/test';

export default defineConfig({
  testDir: './e2e',
  workers: 1,
  reporter: 'list',
  use: {
    baseURL: 'http://localhost:4200',
    browserName: 'chromium',
  },
  // Laufende Server verwenden oder für den Test automatisch starten.
  webServer: [
    {
      command: 'mvn -B -ntp spring-boot:run',
      cwd: '../../../..',
      url: 'http://localhost:8082/students',
      reuseExistingServer: true,
      timeout: 120_000,
    },
    {
      command: 'npm start',
      url: 'http://localhost:4200',
      reuseExistingServer: true,
      timeout: 120_000,
    },
  ],
});
