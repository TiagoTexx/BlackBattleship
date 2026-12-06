package iscteiul.ista.blackbattleship.testsuite129811.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Object em Selenide para a US09 — Consultar os meus torneios.
 */
public class UserStory9Page {

    private static final String MY_TOURNAMENTS_URL = "https://papergames.io/en/t/my-tournaments";
    private final SelenideElement mainContent = $("main");

    /**
     * Abre a página de consulta dos meus torneios.
     */
    public void openMyTournamentsPage() {
        open(MY_TOURNAMENTS_URL);
    }

    /**
     * Interage com o conteúdo principal e valida o carregamento da página de torneios.
     */
    public void verifyMyTournamentsLoaded() {
        mainContent.shouldBe(visible).click();
        assertTrue(WebDriverRunner.url().contains("/t/my-tournaments"),
                "O URL deve corresponder à secção My tournaments.");
    }
}