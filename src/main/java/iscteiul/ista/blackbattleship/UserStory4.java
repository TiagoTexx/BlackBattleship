package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest4} (US04).
 * Encapsula os localizadores CSS e as ações para criar uma sala privada e copiar o link de convite.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL da página inicial do jogo Batalha Naval. */
    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Localizador do botão para selecionar a opção jogar com um amigo. */
    private final By playWithFriendButton = By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    /** Localizador do campo de texto para introduzir o nickname do jogador. */
    private final By nicknameInput = By.cssSelector(".input-xl");

    /** Localizador do botão de confirmação para criar a sala privada. */
    private final By continueButton = By.cssSelector(".p-3 > .btn");

    /** Localizador do elemento que apresenta o link de convite gerado para a sala. */
    private final By inviteLinkSpan = By.cssSelector(".copy-text > span");

    /**
     * Construtor da Page Object Class {@code UserStory4}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory4(WebDriver driver) {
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
     * Seleciona a opção para jogar com um amigo.
     */
    public void selectPlayWithFriend() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton));
        button.click();
    }

    /**
     * Introduz o nickname do jogador no formulário de acesso.
     *
     * @param nickname nome do jogador convidado
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        input.clear();
        input.sendKeys(nickname);
    }

    /**
     * Confirma o nickname e cria a sala privada.
     */
    public void confirmCreatePrivateRoom() {
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        submit.click();
    }

    /**
     * Obtém o texto do link de convite gerado para a sala e clica no mesmo para copiar.
     *
     * @return URL do link de convite da sala privada
     */
    public String clickAndGetInviteLink() {
        WebElement linkElement = wait.until(ExpectedConditions.visibilityOfElementLocated(inviteLinkSpan));
        String inviteUrl = linkElement.getText();
        linkElement.click();
        return inviteUrl;
    }
}