package iscteiul.ista.blackbattleship.testsuite129811.tests;

import iscteiul.ista.blackbattleship.testsuite129811.pages.UserStory4Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de testes em Selenide para a US04 — Convidar um amigo para jogar.
 */
public class UserStory4SelenideTest extends BaseTest {

    private UserStory4Page userStory4Page;

    @BeforeEach
    public void setUp() {
        userStory4Page = new UserStory4Page();
    }

    @Test
    public void testUserStory4() {
        userStory4Page.openBattleshipPage();
        userStory4Page.selectPlayWithFriend();
        userStory4Page.enterNicknameAndCreateRoom("nik");
        userStory4Page.verifyAndCopyInviteLink();
    }
}