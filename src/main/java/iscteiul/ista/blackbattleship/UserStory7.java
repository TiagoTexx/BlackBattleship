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
 * Page Object correspondente a US07: Consultar guia e regras dos jogos.
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "h1")
    public WebElement pageTitle;

    /**
     * Construtor da classe UserStory7.
     *
     * @param driver instancia do WebDriver utilizada no teste
     */
    public UserStory7(WebDriver driver) {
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
     * Obtem o texto do titulo principal da pagina de guias de jogo.
     *
     * @return texto do cabecalho h1 visivel na pagina
     */
    public String obterTituloPagina() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle)).getText().trim();
    }
}