package com.example.pages.playwright;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class WebFormPage {

    private final Page page;
    private Path testFile; // Добавляем поле для хранения файла

    // Локаторы
    private final Locator textInput;
    private final Locator passwordInput;
    private final Locator textarea;
    private final Locator disabledInput;
    private final Locator readonlyInput;
    private final Locator dropdown;
    private final Locator datalistInput;
    private final Locator fileInput;
    private final Locator checkbox;
    private final Locator radioButton;
    private final Locator submitButton;
    private final Locator successMessage;

    public WebFormPage(Page page) {
        this.page = page;

        // Инициализация локаторов
        this.textInput = page.locator("#my-text-id");
        this.passwordInput = page.locator("[name='my-password']");
        this.textarea = page.locator("[name='my-textarea']");
        this.disabledInput = page.locator("[name='my-disabled']");
        this.readonlyInput = page.locator("[name='my-readonly']");
        this.dropdown = page.locator("[name='my-select']");
        this.datalistInput = page.locator("[name='my-datalist']");
        this.fileInput = page.locator("[name='my-file']");
        this.checkbox = page.locator("#my-check-1");
        this.radioButton = page.locator("#my-radio-1");
        this.submitButton = page.locator("button[type='submit']");
        this.successMessage = page.locator("h1");
    }

    // Метод для установки тестового файла
    public void setTestFile(Path testFile) {
        this.testFile = testFile;
    }

    public void open(String url) {
        page.navigate(url);
    }

    public void setTextInput(String text) {
        textInput.fill(text);
    }

    public void verifyTextInput(String expectedText) {
        assertEquals(expectedText, textInput.inputValue());
    }

    public void setPassword(String password) {
        passwordInput.fill(password);
    }

    public void verifyPasswordField() {
        assertTrue(passwordInput.isVisible());
        assertEquals("password", passwordInput.getAttribute("type"));
    }

    public void setTextarea(String text) {
        textarea.fill(text);
    }

    public void verifyTextarea(String expectedText) {
        assertEquals(expectedText, textarea.inputValue());
    }

    public void verifyDisabledInput() {
        assertTrue(disabledInput.isDisabled());
    }

    public void verifyReadonlyInput() {
        assertEquals("readonly", readonlyInput.getAttribute("readonly"));
    }

    public void selectDropdownOptionByValue(String value) {
        dropdown.selectOption(value);
    }

    public void verifyDropdownSelection(String expectedOption) {
        assertEquals(expectedOption, dropdown.inputValue());
    }

    public void setDatalistValue(String value) {
        datalistInput.fill(value);
    }

    public void verifyDatalistValue(String expectedValue) {
        assertEquals(expectedValue, datalistInput.inputValue());
    }

    public void uploadFile(String filePath) {
        fileInput.setInputFiles(new java.io.File(filePath).toPath());
    }

    // Вариант 1: Метод принимает путь к файлу как параметр
    public void verifyFileUpload(String expectedFilePath) {
        String uploadedFileName = fileInput.inputValue();
        assertNotNull(uploadedFileName, "No file was uploaded");
        assertFalse(uploadedFileName.isEmpty(), "File input should contain file name");

        // Можно проверить, что имя файла содержит ожидаемое
        Path path = new java.io.File(expectedFilePath).toPath();
        String fileName = path.getFileName().toString();
        assertTrue(uploadedFileName.contains(fileName) ||
                        uploadedFileName.endsWith(fileName),
                "Uploaded file doesn't match expected. Expected containing: " +
                        fileName + ", got: " + uploadedFileName);
    }

    // Вариант 2: Использовать предустановленный testFile
    public void verifyFileUpload() {
        if (testFile == null) {
            throw new IllegalStateException("Test file not set. Call setTestFile() first.");
        }
        String uploadedFileName = fileInput.inputValue();
        assertNotNull(uploadedFileName, "No file was uploaded");
        assertFalse(uploadedFileName.isEmpty(), "File input should contain file name");

        String expectedFileName = testFile.getFileName().toString();
        assertTrue(uploadedFileName.contains(expectedFileName) ||
                        uploadedFileName.endsWith(expectedFileName),
                "Uploaded file doesn't match expected. Expected containing: " +
                        expectedFileName + ", got: " + uploadedFileName);
    }

    public boolean isCheckboxSelected() {
        return checkbox.isChecked();
    }

    public void toggleCheckbox() {
        checkbox.click();
    }

    public void verifyCheckboxToggled(boolean initialState) {
        if (initialState) {
            assertFalse(checkbox.isChecked(), "Checkbox should be unchecked");
        } else {
            assertTrue(checkbox.isChecked(), "Checkbox should be checked");
        }
    }

    public void selectRadioButton() {
        radioButton.click();
    }

    public void verifyRadioButtonSelected() {
        assertTrue(radioButton.isChecked());
    }

    public void submitForm() {
        submitButton.click();
    }

    public void verifyFormSubmitted() {
        successMessage.waitFor();
        assertTrue(successMessage.isVisible());
        assertTrue(successMessage.textContent().contains("Form submitted"));
    }
}