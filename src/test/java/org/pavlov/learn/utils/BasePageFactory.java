package org.pavlov.learn.utils;

import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;
import org.pavlov.learn.pages.BasePage;

import java.lang.reflect.InvocationTargetException;


/**
 * служит для передачи конфигов при переоходе с одной страницы на другую
 */
@Slf4j
public final class BasePageFactory {

    public static <T extends BasePage> T createPage(final Page page, final Class<T> clazz) {
        BasePage instance;
        try {
            instance = clazz.getDeclaredConstructor().newInstance();
            instance.setAndConfigurePage(page);
            instance.initComponents();
            return clazz.cast(instance);
        } catch (Exception e) {
            log.error("BasePageFactory::createInstance", e);
        }
       throw new NullPointerException("Page class instantiation failed.");
    }
}
