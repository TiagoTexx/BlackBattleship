package iscteiul.ista.blackbattleship.testsuite129812.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da página de um torneio. */
public class UserStory10Page {

    private final SelenideElement abaParticipantes = $(".mdc-tab__text-label > span:nth-child(1)");
    private final SelenideElement abaOverview = $("*[data-test='tab-overview']");
    private final SelenideElement abaPartidas = $("*[data-test='tab-matches']");

    /** Abre a página do torneio. */
    public UserStory10Page abrir() {
        open("/en/t/N5NU-K4q1");
        CookiesBanner.aceitar();
        abaOverview.shouldBe(visible);
        return this;
    }

    /** Abre a lista de participantes. */
    public UserStory10Page abrirParticipantes() {
        abaParticipantes.click();
        return this;
    }

    /** Abre o separador Overview. */
    public UserStory10Page abrirOverview() {
        abaOverview.click();
        return this;
    }

    /** Abre o separador Matches. */
    public UserStory10Page abrirPartidas() {
        abaPartidas.click();
        return this;
    }

    /** Valida que os separadores Overview e Matches estão visíveis. */
    public UserStory10Page validarSeparadores() {
        abaOverview.shouldBe(visible);
        abaPartidas.shouldBe(visible);
        return this;
    }
}