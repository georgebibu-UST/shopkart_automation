package com.shopkart.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

import com.codeborne.selenide.SelenideElement;

public class OrdersPage {
    private final SelenideElement heading = $("h1");

    public OrdersPage verifyOrderConfirmed() {
        heading.shouldHave(text("Order confirmed"));
        return this;
    }
}