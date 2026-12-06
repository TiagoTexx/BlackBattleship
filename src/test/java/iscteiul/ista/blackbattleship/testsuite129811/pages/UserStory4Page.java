package iscteiul.ista.blackbattleship.testsuite129811.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object em Selenide para a US04 — Convidar um amigo para jogar.
 */
public class UserStory4Page {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final SelenideElement playWithFriendButton = $(".w-100:nth-child(1) .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement continueButton = $(".p-3 > .btn");
    private final SelenideElement inviteLinkSpan = $(".copy-text > span");

    /**
     * Abre a página inicial do jogo Batalha Naval.
     */
    public void openBattleshipPage() {
        open(BATTLESHIP_URL);
    }

    /**
     * Seleciona a opção para jogar com um amigo.
     */
    public void selectPlayWithFriend() {
        playWithFriendButton.shouldBe(visible).click();
    }

    /**
     * Introduz o nickname e confirma a criação da sala privada.
     *
     * @param nickname nome do jogador convidado
     */
    public void enterNicknameAndCreateRoom(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(visible).click();
    }

    /**
     * Valida o link de convite gerado e clica no mesmo para o copiar.
     */
    public void verifyAndCopyInviteLink() {
        inviteLinkSpan.shouldBe(visible)
                .shouldHave(text("papergames.io/en/r/"))
                .click();
    }
}