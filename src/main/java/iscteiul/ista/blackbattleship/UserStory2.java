package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest2} (US02).
 * Encapsula os localizadores CSS e as operações para iniciar uma partida rápida online
 * no jogo Batalha Naval da plataforma Papergames.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL da página inicial do jogo Batalha Naval. */
    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Localizador do botão para selecionar partida rápida online. */
    private final By playOnlineButton = By.cssSelector(".fs-090:nth-child(2)");

    /** Localizador do campo de texto para introduzir o nickname do jogador. */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Localizador do botão de confirmação para entrar na fila de jogo online. */
    private final By continueButton = By.cssSelector(".p-3 > .btn");

    /** Localizador do contentor principal da aplicação após entrada na fila. */
    private final By gameContainer = By.cssSelector("app-root, main");

    /**
     * Construtor da Page Object Class {@code UserStory2}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página inicial do Batalha Naval.
     */
    public void openBattleshipPage() {
        driver.get(BATTLESHIP_URL);
    }

    /**
     * Seleciona a opção de partida rápida online.
     */
    public void selectPlayOnline() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playOnlineButton));
        button.click();
    }

    /**
     * Introduz o nickname do jogador no diálogo de registo rápido.
     *
     * @param nickname nome do jogador a utilizar na partida
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        input.clear();
        input.sendKeys(nickname);
    }

    /**
     * Confirma o nickname e submete a entrada na fila de jogo online.
     */
    public void confirmQueueEntry() {
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        submit.click();
    }

    /**
     * Verifica se o ecrã de procura de adversário online está visível.
     *
     * @return {@code true} se o contentor da partida estiver visível, {@code false} caso contrário
     */
    public boolean isOnlineMatchScreenDisplayed() {
        WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(gameContainer));
        return container.isDisplayed();
    }
}