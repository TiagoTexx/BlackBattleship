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
 * Page Object correspondente a US12: Consultar historico de partidas de Batalha Naval.
 */
public class UserStory12 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "h1")
    public WebElement historyTitle;

    /**
     * Construtor da classe UserStory12.
     *
     * @param driver instancia do WebDriver utilizada no teste
     */
    public UserStory12(WebDriver driver) {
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
     * Obtem o texto do cabecalho principal da pagina de historico de partidas.
     *
     * @return texto do titulo h1 apresentado no ecra
     */
    public String obterTituloHistorico() {
        return wait.until(ExpectedConditions.visibilityOf(historyTitle)).getText().trim();
    }
}