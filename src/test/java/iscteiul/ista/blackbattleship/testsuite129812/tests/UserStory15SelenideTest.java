package iscteiul.ista.blackbattleship.testsuite129812.tests;


import iscteiul.ista.blackbattleship.testsuite129812.pages.UserStory15Page;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** US15: navegar pela loja. */
public class UserStory15SelenideTest extends BaseTest {

    /** Visita Coins, Emojis e Monsters, voltando à loja de cada vez. */
    @Test
    void navegarPelaLoja() {
        UserStory15Page loja = new UserStory15Page().abrir();

        loja.abrirCoins();
        webdriver().shouldHave(urlContaining("/en/shop/virtual-coins"));
        loja.voltarALoja();

        loja.abrirEmojis().voltarALoja();
        loja.abrirMonsters().voltarALoja();
    }
}