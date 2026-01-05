package org.pavlov.learn.pages;

import com.microsoft.playwright.Page;

import static org.pavlov.learn.conf.ConfigurationManager.config;

public abstract class BasePage {
    protected Page page;

    public void setAndConfigurePage(final Page page) {
        this.page = page;
        page.setDefaultTimeout(config().timeout());
    }
     public void initComponents(){}
}
