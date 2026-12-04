package com.avishek.context;

import com.avishek.config.ConfigManager;
import com.avishek.drivers.BrowserContextManager;
import com.microsoft.playwright.Page;

public class TestContext {
    private Page page;

    public void initializePage() {
        page = BrowserContextManager.getContext().newPage();
        page.setDefaultTimeout(ConfigManager.getTimeout());
        page.setDefaultNavigationTimeout(ConfigManager.getNavigationTimeout());
    }

    public Page getPage() {
        return page;
    }
}