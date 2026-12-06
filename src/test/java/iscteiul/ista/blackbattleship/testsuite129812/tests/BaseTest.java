package iscteiul.ista.blackbattleship.testsuite129812.tests;


import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Configuração comum a todos os testes Selenide (inclui integração com Allure). */
public abstract class BaseTest {

    /** Configura o Selenide e o listener do Allure. */
    @BeforeAll
    static void configurar() {
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://papergames.io";
        Configuration.browserSize = "1550x830";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void fechar() {
        closeWebDriver();
    }
}