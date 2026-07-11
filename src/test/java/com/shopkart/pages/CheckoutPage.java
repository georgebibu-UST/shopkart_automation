package com.shopkart.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

public class CheckoutPage {
    private final SelenideElement addressInput = $("[id='address']");
    private final SelenideElement placeOrderBtn = $("[class='primary-button']");

    public CheckoutPage enterAddress(String address) {
        addressInput.shouldBe(visible).setValue(address);
        return this;
    }

    public OrdersPage placeOrder() {
        placeOrderBtn.click();
        return new OrdersPage();
    }
}