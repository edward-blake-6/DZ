package com.example.pages.playwright;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class BasePage {

    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateTo(String url) {
        page.navigate(url);
        page.waitForLoadState();
    }

    public Locator $(String selector) {
        return page.locator(selector);
    }

    public void clickOn(String selector) {
        $(selector).click();
    }

    public void typeIn(String selector, String text) {
        $(selector).fill(text);
    }

    public void clearAndType(String selector, String text) {
        $(selector).clear();
        $(selector).fill(text);
    }

    public String getValue(String selector) {
        return $(selector).inputValue();
    }

    public String getTextContent(String selector) {
        return $(selector).textContent();
    }

    public void waitForElement(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(10000));
    }

    public void waitForElementToDisappear(String selector) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(10000));
    }

    public boolean isElementVisible(String selector) {
        return $(selector).isVisible();
    }

    public boolean isElementEnabled(String selector) {
        return $(selector).isEnabled();
    }

    public boolean isElementChecked(String selector) {
        return $(selector).isChecked();
    }

    public void selectOptionByValue(String selector, String value) {
        $(selector).selectOption(value);
    }

    public void selectOptionByLabel(String selector, String label) {
        $(selector).selectOption(new com.microsoft.playwright.options.SelectOption().setLabel(label));
    }

    public void selectOptionByIndex(String selector, int index) {
        $(selector).selectOption(new com.microsoft.playwright.options.SelectOption().setIndex(index));
    }

    // Загрузка файлов
    public void uploadFile(String selector, String filePath) {
        $(selector).setInputFiles(new java.io.File(filePath).toPath());
    }

    public void takeScreenshot() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get("screenshots", "screenshot-" + timestamp + ".png")));
    }

    public String getAttribute(String selector, String attributeName) {
        return $(selector).getAttribute(attributeName);
    }

    public boolean hasAttribute(String selector, String attributeName) {
        return $(selector).getAttribute(attributeName) != null;
    }
}