package iscteiul.ista.blackbattleship.testsuite129811.tests;

import iscteiul.ista.blackbattleship.testsuite129811.pages.UserStory2Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes em Selenide para a US02 — Partida rápida online.
 */
public class UserStory2SelenideTest extends BaseTest {

    private UserStory2Page userStory2Page;

    @BeforeEach
    public void setUp() {
        userStory2Page = new UserStory2Page();
    }

    @Test
    public void testUserStory2() {
        userStory2Page.openBattleshipPage();
        userStory2Page.selectPlayOnline();
        userStory2Page.enterNicknameAndConfirm("nik");
        userStory2Page.verifyOnlineMatchScreenDisplayed();
    }
}