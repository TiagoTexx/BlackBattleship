package iscteiul.ista.blackbattleship.testsuite129759.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide + Page Factory) correspondente a US01:
 * Definir nome de utilizador (nickname) na Batalha Naval.
 */
public class UserStory1Page {

    @FindBy(xpath = "//button[contains(.,'Agree') or contains(.,'Accept') or contains(.,'Consent')]")
    public SelenideElement consentButton;

    @FindBy(xpath = "//span[contains(.,'Play vs robot')]")
    public SelenideElement playVsRobotButton;

    @FindBy(css = "input[formcontrolname='username']")
    public SelenideElement nicknameInput;

    @FindBy(css = "button[type='submit']")
    public SelenideElement continueButton;

    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    public SelenideElement abortGameButton;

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
     * Clica no botao Play vs robot para abrir o pedido de nickname.
     */
    public void clicarPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /**
     * Insere o nickname do jogador no campo de texto.
     *
     * @param nickname nome de utilizador a definir
     */
    public void inserirNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Confirma o nickname clicando no botao Continue.
     */
    public void confirmarNickname() {
        continueButton.shouldBe(enabled).click();
    }

    /**
     * Verifica se o nickname foi aceite e o ecra de jogo carregou.
     */
    public void verificarEcraJogoVisivel() {
        abortGameButton.shouldBe(visible);
    }
}