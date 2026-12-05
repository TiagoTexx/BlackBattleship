package iscteiul.ista.blackbattleship.testsuite129759.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide + Page Factory) correspondente a US07:
 * Consultar guia e regras dos jogos.
 */
public class UserStory7Page {

    @FindBy(xpath = "//button[contains(.,'Agree') or contains(.,'Accept') or contains(.,'Consent')]")
    public SelenideElement consentButton;

    @FindBy(css = "h1")
    public SelenideElement pageTitle;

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
     * Valida se o titulo principal da pagina corresponde ao texto esperado.
     *
     * @param tituloEsperado texto esperado no cabecalho h1
     */
    public void verificarTituloPagina(String tituloEsperado) {
        pageTitle.shouldBe(visible).shouldHave(exactText(tituloEsperado));
    }
}