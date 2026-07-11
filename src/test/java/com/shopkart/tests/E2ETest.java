package com.shopkart.tests;

import com.shopkart.pages.CatalogPage;
import com.shopkart.pages.CheckoutPage;
import com.shopkart.pages.LoginPage;
import com.shopkart.pages.CartPage;
import com.shopkart.pages.OrdersPage;
import org.junit.jupiter.api.Test;

import com.codeborne.selenide.ElementsCollection;
import static com.codeborne.selenide.CollectionCondition.*;
import com.codeborne.selenide.Configuration;

public class E2ETest {
    @Test
    void endToEnd() throws InterruptedException {
        CatalogPage catalogPage = new LoginPage()
                .openPage()
                .enterEmail("alice@shopkart.test")
                .enterPassword("alice@123")
                .clickSignIn();

        catalogPage.isSignedIn();

        catalogPage.searchFor("bottle");

        ElementsCollection cards = catalogPage.cards().shouldBe(sizeGreaterThan(0));

        catalogPage.addFirstToCart();

        CartPage cartPage = catalogPage.openCart();

        CheckoutPage checkoutPage = cartPage.verifyLoaded().proceedToCheckout();

        OrdersPage ordersPage = checkoutPage.enterAddress("Example Address").placeOrder();

        ordersPage.verifyOrderConfirmed();
    }
}