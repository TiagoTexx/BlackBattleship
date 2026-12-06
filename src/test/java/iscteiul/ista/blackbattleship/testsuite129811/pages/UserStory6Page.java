package iscteiul.ista.blackbattleship.testsuite129811.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object em Selenide para a US06 — Efetuar disparos e acompanhar o estado do jogo.
 */
public class UserStory6Page {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement continueButton = $(".p-3 > .btn");
    private final SelenideElement cell33 = $(".cell-3-3 .circle");
    private final SelenideElement cell44 = $(".cell-4-4 .circle");
    private final ElementsCollection boardCells = $$("[class*='cell-']");

    /**
     * Abre a página inicial do jogo Batalha Naval.
     */
    public void openBattleshipPage() {
        open(BATTLESHIP_URL);
    }

    /**
     * Inicia partida contra o robot e preenche o nickname caso o diálogo apareça.
     *
     * @param nickname nome do jogador
     */
    public void startMatchAgainstRobot(String nickname) {
        playVsRobotButton.shouldBe(visible).click();
        sleep(1000);
        if (nicknameInput.isDisplayed()) {
            nicknameInput.setValue(nickname);
            continueButton.shouldBe(visible).click();
        }
    }

    /**
     * Efetua disparos consecutivos nas células (3,3) e (4,4) da grelha adversária.
     */
    public void fireShots() {
        cell33.shouldBe(visible).click();
        sleep(1500);
        cell44.shouldBe(visible).click();
    }

    /**
     * Valida que o tabuleiro permanece ativo após os disparos.
     */
    public void verifyBoardActive() {
        boardCells.shouldHave(CollectionCondition.sizeGreaterThan(0));
    }
}