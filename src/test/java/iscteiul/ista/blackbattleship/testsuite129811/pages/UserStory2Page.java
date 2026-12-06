package iscteiul.ista.blackbattleship.testsuite129811.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object em Selenide para a US02 — Partida rápida online.
 */
public class UserStory2Page {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final SelenideElement playOnlineButton = $(".fs-090:nth-child(2)");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement continueButton = $(".p-3 > .btn");
    private final SelenideElement gameContainer = $("app-root, main");

    /**
     * Abre a página inicial do jogo Batalha Naval.
     */
    public void openBattleshipPage() {
        open(BATTLESHIP_URL);
    }

    /**
     * Seleciona a opção de partida rápida online.
     */
    public void selectPlayOnline() {
        playOnlineButton.shouldBe(visible).click();
    }

    /**
     * Introduz o nickname e confirma a entrada na fila de jogo.
     *
     * @param nickname nome do jogador a utilizar
     */
    public void enterNicknameAndConfirm(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(visible).click();
    }

    /**
     * Verifica se o ecrã de procura de adversário online está visível.
     */
    public void verifyOnlineMatchScreenDisplayed() {
        gameContainer.shouldBe(visible);
    }
}