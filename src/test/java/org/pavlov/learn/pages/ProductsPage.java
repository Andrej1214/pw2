package org.pavlov.learn.pages;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;
import org.pavlov.learn.component.Header;
import org.pavlov.learn.component.SideNavMenu;

public class ProductsPage extends BasePage{

    private Header header;
    private SideNavMenu sideNavMenu;

    @Override
    public void initComponents(){
        header = new Header(page);
        sideNavMenu = new SideNavMenu(page);
    }

    @Step("Получить заголовок страницы 'Products'")
    public Locator getTitle(){
        return page.locator(".title");
    }
    //...

    // так как на страниые есть элеименты, которые мы хотим переиспользовать, то мы не реализуем метод initComponents()

}
