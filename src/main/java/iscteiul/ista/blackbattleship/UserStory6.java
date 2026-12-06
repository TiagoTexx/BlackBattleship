package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest6} (US06).
 * Encapsula os localizadores CSS e as operações para iniciar partida contra o robot
 * e efetuar disparos na grelha do adversário.
 */
public class UserStory6 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL da página inicial do jogo Batalha Naval. */
    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Localizador do botão para iniciar partida contra o robot. */
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Localizador do campo de texto para o nickname (apresentado numa sessão limpa). */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Localizador do botão de confirmação do nickname. */
    private final By continueButton = By.cssSelector(".p-3 > .btn");

    /** Localizador da célula (3,3) da grelha adversária para o primeiro disparo. */
    private final By cell33 = By.cssSelector(".cell-3-3 .circle");

    /** Localizador da célula (4,4) da grelha adversária para o segundo disparo. */
    private final By cell44 = By.cssSelector(".cell-4-4 .circle");

    /**
     * Construtor da Page Object Class {@code UserStory6}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory6(WebDriver driver) {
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
     * Inicia uma partida contra o robot e preenche o nickname caso o modal de convidado seja apresentado.
     *
     * @param nickname nome do jogador a utilizar
     */
    public void startMatchAgainstRobot(String nickname) {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        button.click();

        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement input = shortWait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
            input.clear();
            input.sendKeys(nickname);

            WebElement submit = shortWait.until(ExpectedConditions.elementToBeClickable(continueButton));
            submit.click();
        } catch (Exception ignored) {
            // Avança diretamente caso o nickname já exista na sessão
        }
    }

    /**
     * Efetua o primeiro disparo na célula (3,3) da grelha adversária.
     */
    public void fireAtCell33() {
        WebElement target = wait.until(ExpectedConditions.elementToBeClickable(cell33));
        target.click();
    }

    /**
     * Efetua o segundo disparo na célula (4,4) da grelha adversária.
     */
    public void fireAtCell44() {
        WebElement target = wait.until(ExpectedConditions.elementToBeClickable(cell44));
        target.click();
    }

    /**
     * Verifica se a grelha do jogo permanece visível e ativa após os disparos.
     *
     * @return {@code true} se existirem células da grelha visíveis no tabuleiro
     */
    public boolean isBoardActive() {
        return !driver.findElements(By.cssSelector("[class*='cell-']")).isEmpty();
    }
}