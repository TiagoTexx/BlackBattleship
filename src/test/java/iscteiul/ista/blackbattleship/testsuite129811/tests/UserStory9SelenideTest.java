package iscteiul.ista.blackbattleship.testsuite129811.tests;

import iscteiul.ista.blackbattleship.testsuite129811.pages.UserStory9Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes em Selenide para a US09 — Consultar os meus torneios.
 */
public class UserStory9SelenideTest extends BaseTest {

    private UserStory9Page userStory9Page;

    @BeforeEach
    public void setUp() {
        userStory9Page = new UserStory9Page();
    }

    @Test
    public void testUserStory9() {
        userStory9Page.openMyTournamentsPage();
        userStory9Page.verifyMyTournamentsLoaded();
    }
}