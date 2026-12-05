package iscteiul.ista.blackbattleship.testsuite129759.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide + Page Factory) correspondente a US12:
 * Consultar historico de partidas de Batalha Naval.
 */
public class UserStory12Page {

    @FindBy(xpath = "//button[contains(.,'Agree') or contains(.,'Accept') or contains(.,'Consent')]")
    public SelenideElement consentButton;

    @FindBy(css = "h1")
    public SelenideElement historyTitle;

    /**
     * Fecha o aviso de cookies/privacidade caso seja apresentado no carregamento inicial.
     */
    public void aceitarCookiesSeExistir() {
        try {
            consentButton.shouldBe(visible, Duration.ofSeconds(3)).click();
        } catch (Throwable ignored) {
            // O aviso nao apareceu; prossegue normalmente
        }
    }

    /**
     * Valida o texto apresentado no cabecalho principal da pagina de historico.
     *
     * @param tituloEsperado texto esperado no cabecalho h1
     */
    public void verificarTituloHistorico(String tituloEsperado) {
        historyTitle.shouldBe(visible).shouldHave(exactText(tituloEsperado));
    }
}