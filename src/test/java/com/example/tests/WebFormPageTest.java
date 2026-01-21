package com.example.tests;

import com.example.pages.WebFormPage;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static com.codeborne.selenide.Selenide.*;
import static org.assertj.core.api.Assertions.assertThat;

public class WebFormPageTest {

    private WebFormPage webFormPage;
    private Path testFile;

    @BeforeEach
    public void setup() throws IOException {
        webFormPage = new WebFormPage();

        testFile = Files.createTempFile("test", ".txt");
        Files.write(testFile, "test content".getBytes());
    }

    @AfterEach
    public void teardown() throws IOException {
        Files.deleteIfExists(testFile);

        closeWebDriver();
    }

    @Test
    @Story("Ввод текста")
    @Description("Проверка ввода текста в текстовое поле")
    public void testTextInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.setTextInput("Test");
        webFormPage.verifyTextInput("Test");
    }

    @Test
    @Description("Проверка ввода пароля")
    public void testPasswordInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.setPassword("secret");
        webFormPage.verifyPasswordField();
    }

    @Test
    @Description("Проверка ввода в textarea")
    public void testTextarea() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.setTextarea("Text");
        webFormPage.verifyTextarea("Text");
    }

    @Test
    @Description("Проверка disabled поля")
    public void testDisabledInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.verifyDisabledInput();
    }

    @Test
    @Description("Проверка readonly поля")
    public void testReadonlyInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.verifyReadonlyInput();
    }

    @Test
    @Description("Проверка выбора из dropdown")
    public void testDropdownSelect() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.selectDropdownOptionByValue("1");
        webFormPage.verifyDropdownSelection("One");
    }

    @Test
    @Description("Проверка ввода через datalist")
    public void testDatalistInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.setDatalistValue("San Francisco");
        webFormPage.verifyDatalistValue("San Francisco");
    }

    @Test
    @Description("Проверка загрузки файла")
    public void testFileInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.uploadFile(testFile.toAbsolutePath().toString());
        webFormPage.verifyFileUpload();
    }

    @Test
    @Description("Проверка работы чекбокса")
    public void testCheckbox() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        boolean initialState = webFormPage.isCheckboxSelected();
        webFormPage.toggleCheckbox();
        webFormPage.verifyCheckboxToggled(initialState);
    }

    @Test
    @Description("Проверка работы радио кнопки")
    public void testRadioButton() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.selectRadioButton();
        webFormPage.verifyRadioButtonSelected();
    }

    @Test
    @Description("Проверка отправки формы")
    public void testSubmitForm() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");

        webFormPage.setTextInput("Test");
        webFormPage.submitForm();

        webFormPage.verifyFormSubmitted();
    }
}