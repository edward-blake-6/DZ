package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.example.utils.TestConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    @BeforeAll
    public static void setupAll() {
        TestConfig.setup();
    }

    @BeforeEach
    public void setup() {
        Configuration.timeout = 10000;
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}