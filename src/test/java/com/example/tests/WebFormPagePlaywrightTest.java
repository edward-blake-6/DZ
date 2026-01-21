package com.example.tests;

import com.example.pages.playwright.WebFormPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WebFormPagePlaywrightTest {

    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;
    WebFormPage webFormPage;
    Path testFile;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @AfterAll
    static void closeBrowser() {
        playwright.close();
    }

    @BeforeEach
    void createContextAndPage() throws IOException {
        context = browser.newContext();
        page = context.newPage();
        webFormPage = new WebFormPage(page);

        testFile = Files.createTempFile("test", ".txt");
        Files.write(testFile, "test content".getBytes());
    }

    @AfterEach
    void closeContext() throws IOException {
        context.close();
        Files.deleteIfExists(testFile);
    }

    @Test
    void testTextInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        webFormPage.setTextInput("Test");
        webFormPage.verifyTextInput("Test");
    }

    @Test
    void testPasswordInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        webFormPage.setPassword("secret");
        webFormPage.verifyPasswordField();
    }

    @Test
    void testFileInput() {
        webFormPage.open("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        webFormPage.uploadFile(testFile.toAbsolutePath().toString());
        webFormPage.verifyFileUpload();
    }

}