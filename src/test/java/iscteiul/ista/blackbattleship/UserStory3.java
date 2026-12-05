package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object correspondente a US03: Iniciar uma partida de Batalha Naval contra um robot (IA).
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//span[contains(.,'Play vs robot')]")
    public WebElement playVsRobotButton;

    @FindBy(css = "input[formcontrolname='username']")
    public WebElement nicknameInput;

    @FindBy(css = "button[type='submit']")
    public WebElement continueButton;

    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    public WebElement abortGameButton;

    /**
     * Construtor da classe UserStory3.
     *
     * @param driver instancia do WebDriver utilizada no teste
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Fecha o aviso de cookies/privacidade caso seja apresentado no carregamento inicial.
     */
    public void aceitarCookiesSeExistir() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement consentButton = shortWait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Agree') or contains(.,'Accept') or contains(.,'Consent')]")
            ));
            consentButton.click();
        } catch (Exception ignored) {
            // O aviso nao apareceu; prossegue normalmente
        }
    }

    /**
     * Seleciona a opcao Play vs robot para iniciar partida contra IA.
     */
    public void selecionarJogarContraRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Preenche o nickname de visitante.
     *
     * @param nickname nome de utilizador temporario
     */
    public void preencherNicknameVisitante(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /**
     * Submete o nickname para entrar na sala de jogo contra o robot.
     */
    public void submeterNickname() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Confirma que a partida contra o robot iniciou atraves da presenca do botao Abort game.
     *
     * @return true se a sala de jogo contra o robot estiver ativa
     */
    public boolean isPartidaContraRobotIniciada() {
        return wait.until(ExpectedConditions.visibilityOf(abortGameButton)).isDisplayed();
    }
}