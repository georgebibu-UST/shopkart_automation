package com.shopkart.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.CollectionCondition.*;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

public class CartPage {
    private final SelenideElement checkoutBtn = $("[class='primary-button']");
    private final ElementsCollection cartRows = $$("tbody tr");

    public CartPage verifyLoaded() {
        cartRows.shouldHave(sizeGreaterThan(0));
        return this;
    }

    public CheckoutPage proceedToCheckout() {
        checkoutBtn.click();
        return new CheckoutPage();
    }
}