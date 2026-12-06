package iscteiul.ista.blackbattleship.testsuite129812.tests;


import iscteiul.ista.blackbattleship.testsuite129812.pages.UserStory16Page;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** US16: consultar os planos de subscrição. */
public class UserStory16SelenideTest extends BaseTest {

    /** Gruppo → Remove ads → Plus. */
    @Test
    void consultarPlanos() {
        UserStory16Page planos = new UserStory16Page().abrirGruppo();
        planos.clicarRemoveAds();
        webdriver().shouldHave(urlContaining("/en/pricing/plus"));
        planos.abrirPlus();
    }
}