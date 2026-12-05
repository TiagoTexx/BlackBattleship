package iscteiul.ista.blackbattleship.testsuite129759;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite129759.pages.UserStory7Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitacao em Selenide para a US07 (Consultar guia e regras do jogo).
 */
public class UserStory7SelenideTest {

    private UserStory7Page userStory7Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory7Page = open("https://papergames.io/docs/game-guides/", UserStory7Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    public void userStoryTest7() {
        userStory7Page.aceitarCookiesSeExistir();
        userStory7Page.verificarTituloPagina("Game Guides");
    }
}