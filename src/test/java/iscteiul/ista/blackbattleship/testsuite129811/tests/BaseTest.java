package iscteiul.ista.blackbattleship.testsuite129811.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;

/**
 * Configuração base para os testes em Selenide e registo de eventos no Allure Report.
 */
public abstract class BaseTest {

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1294x1392";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }
}