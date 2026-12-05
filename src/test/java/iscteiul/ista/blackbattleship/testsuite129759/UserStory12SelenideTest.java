package iscteiul.ista.blackbattleship.testsuite129759;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite129759.pages.UserStory12Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitacao em Selenide para a US12 (Consultar historico de partidas de Batalha Naval).
 */
public class UserStory12SelenideTest {

    private UserStory12Page userStory12Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory12Page = open("https://papergames.io/en/match-history?gameType=Battleships", UserStory12Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    public void userStoryTest12() {
        userStory12Page.aceitarCookiesSeExistir();
        userStory12Page.verificarTituloHistorico("You are not authenticated");
    }
}