package iscteiul.ista.blackbattleship.testsuite129759;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite129759.pages.UserStory3Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitacao em Selenide para a US03 (Jogar contra um robot).
 */
public class UserStory3SelenideTest {

    private UserStory3Page userStory3Page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        userStory3Page = open("https://papergames.io/en/battleship", UserStory3Page.class);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    public void userStoryTest3() {
        userStory3Page.aceitarCookiesSeExistir();
        userStory3Page.selecionarJogarContraRobot();
        userStory3Page.preencherNicknameVisitante("Jogador129759");
        userStory3Page.submeterNickname();
        userStory3Page.verificarPartidaContraRobotIniciada();
    }
}