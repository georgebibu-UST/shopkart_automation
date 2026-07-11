package com.shopkart.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

public class CatalogPage {
    private final SelenideElement signOutButton = $("button[aria-label='Sign out']");
    private final SelenideElement searchInput = $("[id='catalog-search']");
    private final SelenideElement searchBtn = $("[type='submit']");
    private final ElementsCollection cards = $$("[role='article']");
    private final SelenideElement cartBtn = $$("[type='button']").findBy(text("Cart"));
    private final SelenideElement successAlert = $(".alert.success");

    public CatalogPage isSignedIn() {
        signOutButton.shouldBe(visible);
        return this;
    }

    public CatalogPage searchFor(String keyword) {
        searchInput.shouldBe(visible).setValue(keyword);
        searchBtn.click();
        return this;
    }

    public CatalogPage addFirstToCart() {
        cards.first().$$("button").findBy(text("Add to cart")).click();
        successAlert.shouldBe(visible);
        return this;
    }

    public CartPage openCart() {
        cartBtn.click();
        return new CartPage();
    }

    public ElementsCollection cards() {
        return cards;
    }
}