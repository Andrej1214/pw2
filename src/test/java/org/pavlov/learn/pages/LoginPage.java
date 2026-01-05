package org.pavlov.learn.pages;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;
import org.pavlov.learn.utils.BasePageFactory;

import static org.pavlov.learn.conf.ConfigurationManager.config;

public class LoginPage extends BasePage{

    // так как на страниые нет элеиментов которые нужно переиспользовать, то мы не реализуем метод initComponents()


    @Step("Переход на страницу авторизации")
    public LoginPage open(){
        page.navigate(config().baseUrl());
        return this;
    }
    @Step("В поле 'username' подставляем знаячение <username>")
    public LoginPage setUsername(final String username){
        page.fill("id=user-name", username);
        return this;
    }
    @Step("В поле 'password' подставляем знаячение <password>")
    public LoginPage setPassword(final String password){
        page.fill("id=password", password);
        return this;
    }
    @Step("Get error message")
    public Locator getErrorMessage(){
        return page.locator(".error-message-container h3");
    }

    @Step("")
    public ProductsPage submitLogin(){
        page.click("id=login-button");
        return BasePageFactory.createPage(page, ProductsPage.class);
    }

    @Step("Вхожу как <username>")
    public ProductsPage loginAs(final String username, final String password){
        open();
        setUsername(username);
        setPassword(password);
        return submitLogin();
    }

}
