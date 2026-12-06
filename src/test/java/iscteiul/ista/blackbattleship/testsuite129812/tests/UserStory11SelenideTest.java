package iscteiul.ista.blackbattleship.testsuite129812.tests;

import iscteiul.ista.blackbattleship.testsuite129812.pages.UserStory11Page;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** US11: consultar o sistema de classificação Ranka. */
public class UserStory11SelenideTest extends BaseTest {

    /** Abre a página Ranka, percorre-a e valida o URL. */
    @Test
    void consultarSistemaRanka() {
        new UserStory11Page().abrir().scrollParaOFim().scrollParaOTopo();
        webdriver().shouldHave(urlContaining("/en/blog/ranka"));
    }
}