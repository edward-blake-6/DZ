package com.example.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

public class WebFormPage extends BasePage {

    private final SelenideElement textInput = $("#my-text-id");
    private final SelenideElement passwordInput = $(byName("my-password"));
    private final SelenideElement textarea = $(byName("my-textarea"));
    private final SelenideElement disabledInput = $(byName("my-disabled"));
    private final SelenideElement readonlyInput = $(byName("my-readonly"));
    private final SelenideElement dropdown = $(byName("my-select"));
    private final SelenideElement datalistInput = $(byName("my-datalist"));
    private final SelenideElement fileInput = $(byName("my-file"));
    private final SelenideElement checkbox = $("#my-check-1");
    private final SelenideElement radioButton = $("#my-radio-1");
    private final SelenideElement submitButton = $(by("type", "submit"));
    private final SelenideElement successMessage = $("h1");
    private final SelenideElement datalistOptions = $("datalist");

    public void open(String url) {
        Selenide.open(url);
    }

    public void setTextInput(String text) {
        textInput.setValue(text);
    }

    public void verifyTextInput(String expectedText) {
        textInput.shouldHave(value(expectedText));
    }

    public void setPassword(String password) {
        passwordInput.setValue(password);
    }

    public void verifyPasswordField() {
        passwordInput.shouldBe(visible)
                .shouldHave(attribute("type", "password"));
    }

    public void setTextarea(String text) {
        textarea.setValue(text);
    }

    public void verifyTextarea(String expectedText) {
        textarea.shouldHave(value(expectedText));
    }

    public void verifyDisabledInput() {
        disabledInput.shouldBe(disabled);
    }

    public void verifyReadonlyInput() {
        readonlyInput.shouldHave(attribute("readonly"));
    }

    public void selectDropdownOptionByValue(String value) {
        dropdown.selectOptionByValue(value);
    }

    public void verifyDropdownSelection(String expectedOption) {
        dropdown.getSelectedOption().shouldHave(text(expectedOption));
    }

    public void setDatalistValue(String value) {
        datalistInput.setValue(value);
    }

    public void verifyDatalistValue(String expectedValue) {
        datalistInput.shouldHave(value(expectedValue));
    }

    public void uploadFile(String filePath) {
        fileInput.uploadFile(new java.io.File(filePath));
    }

    public void verifyFileUpload() {
        // Проверяем что файл был загружен
        fileInput.shouldNotHave(value(""));
    }

    public boolean isCheckboxSelected() {
        return checkbox.isSelected();
    }

    public void toggleCheckbox() {
        checkbox.click();
    }

    public void verifyCheckboxToggled(boolean initialState) {
        if (initialState) {
            checkbox.shouldNotBe(checked);
        } else {
            checkbox.shouldBe(checked);
        }
    }

    public void selectRadioButton() {
        radioButton.click();
    }

    public void verifyRadioButtonSelected() {
        radioButton.shouldBe(checked);
    }

    public void submitForm() {
        submitButton.click();
    }

    public void verifyFormSubmitted() {
        successMessage.shouldBe(visible)
                .shouldHave(text("Form submitted"));
    }
}