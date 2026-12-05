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
 * Page Object correspondente a US01: Definir nome de utilizador (nickname) na Batalha Naval.
 */
public class UserStory1 {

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
     * Construtor da classe UserStory1.
     *
     * @param driver instancia do WebDriver utilizada no teste
     */
    public UserStory1(WebDriver driver) {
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
     * Clica no botao Play vs robot para abrir o pedido de nickname.
     */
    public void clicarPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Insere o nickname do jogador no campo de texto.
     *
     * @param nickname nome de utilizador a definir
     */
    public void inserirNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /**
     * Confirma o nickname clicando no botao Continue.
     */
    public void confirmarNickname() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Verifica se o nickname foi aceite e o ecra de jogo carregou.
     *
     * @return true se o botao Abort game estiver visivel no ecra de jogo
     */
    public boolean isEcraJogoVisivel() {
        return wait.until(ExpectedConditions.visibilityOf(abortGameButton)).isDisplayed();
    }
}