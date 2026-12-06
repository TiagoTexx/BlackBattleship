package iscteiul.ista.blackbattleship.testsuite129812.tests;

import iscteiul.ista.blackbattleship.testsuite129812.pages.UserStory10Page;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** US10: visualizar os detalhes de um torneio. */
public class UserStory10SelenideTest extends BaseTest {

    /** Navega pelos separadores do torneio. */
    @Test
    void visualizarDetalhesDoTorneio() {
        new UserStory10Page().abrir()
                .abrirParticipantes()
                .abrirOverview()
                .abrirPartidas()
                .validarSeparadores();
        webdriver().shouldHave(urlContaining("/en/t/N5NU-K4q1"));
    }
}