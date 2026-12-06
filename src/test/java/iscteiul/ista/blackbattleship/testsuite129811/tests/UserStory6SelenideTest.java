package iscteiul.ista.blackbattleship.testsuite129811.tests;

import iscteiul.ista.blackbattleship.testsuite129811.pages.UserStory6Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes em Selenide para a US06 — Efetuar disparos e acompanhar o estado do jogo.
 */
public class UserStory6SelenideTest extends BaseTest {

    private UserStory6Page userStory6Page;

    @BeforeEach
    public void setUp() {
        userStory6Page = new UserStory6Page();
    }

    @Test
    public void testUserStory6() {
        userStory6Page.openBattleshipPage();
        userStory6Page.startMatchAgainstRobot("nik");
        userStory6Page.fireShots();
        userStory6Page.verifyBoardActive();
    }
}