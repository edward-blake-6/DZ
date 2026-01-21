package com.example.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;

public abstract class BasePage {

    public SelenideElement find(String cssSelector) {
        return $(cssSelector);
    }

    public SelenideElement find(By locator) {
        return $(locator);
    }

    public void open(String url) {
        com.codeborne.selenide.Selenide.open(url);
    }

    public String getTitle() {
        return title();
    }

    public String getCurrentUrl() {
        return WebDriverRunner.getWebDriver().getCurrentUrl();
    }
}