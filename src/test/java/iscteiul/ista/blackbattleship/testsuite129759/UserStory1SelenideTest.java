package iscteiul.ista.blackbattleship.testsuite129759;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite129759.pages.UserStory1Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitacao em Selenide para a US01 (Definir nickname).
 */
public class UserStory1SelenideTest {

    private UserStory1Page userStory1Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory1Page = open("https://papergames.io/en/battleship", UserStory1Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    public void userStoryTest1() {
        userStory1Page.aceitarCookiesSeExistir();
        userStory1Page.clicarPlayVsRobot();
        userStory1Page.inserirNickname("Jogador129759");
        userStory1Page.confirmarNickname();
        userStory1Page.verificarEcraJogoVisivel();
    }
}