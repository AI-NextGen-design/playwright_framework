package com.avishek.drivers;

import com.avishek.config.ConfigManager;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class BrowserManager {

    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();

    public static void initialize() {
        if (browser.get() != null) {
            return;
        }

        Playwright playwright = PlayWrightManager.getPlaywright();
        if (playwright == null) {
            throw new IllegalStateException("Playwright is not initialized");
        }

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(ConfigManager.isHeadless());

        String browserName = ConfigManager.getBrowser().toLowerCase();
        Browser launched = switch (browserName) {
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit"  -> playwright.webkit().launch(options);
            default        -> playwright.chromium().launch(options);
        };

        browser.set(launched);
    }

    public static Browser getBrowser() {
        return browser.get();
    }

    public static void close() {
        Browser instance = browser.get();
        try {
            if (instance != null) {
                instance.close();
            }
        } finally {
            browser.remove();
        }
    }
}