package org.pavlov.learn.tests;

import org.junit.jupiter.api.Test;
import org.pavlov.learn.pages.ProductsPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest{
    @Test
    public void testCorrectLoginCredentials() {
        ProductsPage productsPage = loginPage.loginAs("standard_user","secret_sauce");
        assertThat(productsPage.getTitle()).hasText("Products");
    }
    @Test
    public void testLockedOutUser() {
        ProductsPage productsPage = loginPage.loginAs("wrong","fake");
        assertThat(loginPage.getErrorMessage()).hasText("Epic sadface: Username and password are incorrect");
    }
}
