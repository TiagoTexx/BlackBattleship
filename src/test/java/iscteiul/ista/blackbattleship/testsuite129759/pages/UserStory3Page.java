package iscteiul.ista.blackbattleship.testsuite129759.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide + Page Factory) correspondente a US03:
 * Iniciar uma partida de Batalha Naval contra um robot (IA).
 */
public class UserStory3Page {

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
     * Seleciona a opcao Play vs robot para iniciar partida contra IA.
     */
    public void selecionarJogarContraRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /**
     * Preenche o nickname de visitante.
     *
     * @param nickname nome de utilizador temporario
     */
    public void preencherNicknameVisitante(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Submete o nickname para entrar na sala de jogo contra o robot.
     */
    public void submeterNickname() {
        continueButton.shouldBe(enabled).click();
    }

    /**
     * Confirma que a partida contra o robot iniciou atraves da presenca do botao Abort game.
     */
    public void verificarPartidaContraRobotIniciada() {
        abortGameButton.shouldBe(visible);
    }
}