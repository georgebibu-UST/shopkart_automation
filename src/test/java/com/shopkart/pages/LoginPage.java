package com.shopkart.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

public class LoginPage {
    private final SelenideElement emailInput = $("[id='email']");
    private final SelenideElement passwordInput = $("[id='password']");
    private final SelenideElement signInBtn = $("[class='primary-button']");

    public LoginPage openPage() {
        open("http://localhost:5173/login");
        return this;
    }

    public LoginPage enterEmail(String email) {
        emailInput.shouldBe(visible).setValue(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.shouldBe(visible).setValue(password);
        return this;
    }

    public CatalogPage clickSignIn() {
        signInBtn.click();
        return new CatalogPage();
    }
}