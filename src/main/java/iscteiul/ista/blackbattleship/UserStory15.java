package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Class da User Story 15: navegar pela loja (Shop) e pelas
 * secções de moedas virtuais, emojis e monstros/avatares.
 */
public class UserStory15 {

    private static final String BASE_URL = "https://papergames.io";
    private static final String CAMINHO_LOJA = "/en/shop";

    private final WebDriver driver;
    private final WebDriverWait wait;
    /** Botão de aceitar o consentimento de cookies. */
    private final By botaoConsentimento = By.cssSelector(".fc-cta-consent");

    /** Ligação para a secção Coins. */
    private final By linkCoins = By.linkText("Coins");

    /** Imagem/ligação da secção Monsters. */
    private final By linkMonsters = By.cssSelector(".box-shadow-1:nth-child(2) .w-75");

    /** Imagem/ligação da secção Emojis. */
    private final By linkEmojis = By.cssSelector(".box-shadow-1:nth-child(3) .w-75");

    /** Ligação "Shop" do breadcrumb, para voltar à loja. */
    private final By breadcrumbLoja = By.cssSelector(".xng-breadcrumb-link");

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado
     */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Aceita o banner de cookies, caso esteja visível. */
    public void aceitarCookies() {
        List<WebElement> botoes = driver.findElements(botaoConsentimento);
        if (!botoes.isEmpty() && botoes.get(0).isDisplayed()) {
            botoes.get(0).click();
            pausa(1000);
        }
    }

    /** Abre a página principal da loja. */
    public void abrirLoja() {
        driver.get(BASE_URL + CAMINHO_LOJA);
        wait.until(ExpectedConditions.visibilityOfElementLocated(linkCoins));
        pausa(1500);
    }

    /** Abre a secção das moedas virtuais. */
    public void abrirCoins() {
        clicar(linkCoins);
    }

    /** Abre a secção dos emojis. */
    public void abrirEmojis() {
        clicar(linkEmojis);
    }

    /** Abre a secção dos monstros. */
    public void abrirMonsters() {
        clicar(linkMonsters);
    }

    /** Volta à loja através do breadcrumb. */
    public void voltarALoja() {
        clicar(breadcrumbLoja);
        wait.until(ExpectedConditions.visibilityOfElementLocated(linkCoins));
    }

    /** @return o URL atual do browser */
    public String getUrlAtual() {
        return driver.getCurrentUrl();
    }

    private void clicar(By localizador) {
        aceitarCookies();
        WebElement elemento = wait.until(ExpectedConditions.elementToBeClickable(localizador));
        try {
            elemento.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
        }
        pausa(1500);
    }

    private void pausa(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
