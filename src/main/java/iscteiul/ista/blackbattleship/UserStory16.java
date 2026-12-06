package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 16: consultar os planos de subscrição
 * Gruppo e Plus (remoção de anúncios) no site Papergames.
 */
public class UserStory16 {

    private static final String BASE_URL = "https://papergames.io";
    private static final String CAMINHO_GRUPPO = "/en/pricing/gruppo";
    private static final String CAMINHO_PLUS = "/en/pricing/plus";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Ligação "Remove ads" que leva ao plano Plus. */
    private final By linkRemoveAds = By.linkText("Remove ads");

    /** Corpo da página. */
    private final By corpoPagina = By.tagName("body");

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado
     */
    public UserStory16(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do plano Gruppo. */
    public void abrirPlanoGruppo() {
        driver.get(BASE_URL + CAMINHO_GRUPPO);
        wait.until(ExpectedConditions.visibilityOfElementLocated(corpoPagina));
        pausa(1500);
    }

    /** Clica na ligação "Remove ads" da página do plano Gruppo. */
    public void clicarRemoveAds() {
        wait.until(ExpectedConditions.elementToBeClickable(linkRemoveAds)).click();
        pausa(1500);
    }

    /** Abre diretamente a página do plano Plus. */
    public void abrirPlanoPlus() {
        driver.get(BASE_URL + CAMINHO_PLUS);
        wait.until(ExpectedConditions.visibilityOfElementLocated(corpoPagina));
        pausa(1500);
    }

    /** @return o URL atual do browser */
    public String getUrlAtual() {
        return driver.getCurrentUrl();
    }

    /** @return true se o corpo da página estiver visível */
    public boolean corpoVisivel() {
        return driver.findElement(corpoPagina).isDisplayed();
    }

    private void pausa(long milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}