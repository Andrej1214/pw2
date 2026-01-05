package org.pavlov.learn.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

import static org.pavlov.learn.conf.ConfigurationManager.config;

public class BrowserManager {
    public static Browser getBrowser(final Playwright playwright) {
        return BrowserFactory.valueOf(config().browser().toUpperCase()).createInstance(playwright);
    }
}
