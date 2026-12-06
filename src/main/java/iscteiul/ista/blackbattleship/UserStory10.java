package iscteiul.ista.blackbattleship;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 10: visualizar os detalhes de um torneio
 * (participantes, visão geral e partidas) no site Papergames.
 */
public class UserStory10 {

    private static final String BASE_URL = "https://papergames.io";
    private static final String CAMINHO_TORNEIO = "/en/t/N5NU-K4q1";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Separador dos participantes (localizador gravado no Selenium IDE). */
    private final By abaParticipantes = By.cssSelector(".mdc-tab__text-label > span:nth-child(1)");

    /** Separador Overview. */
    private final By abaOverview = By.cssSelector("*[data-test=\"tab-overview\"]");

    /** Separador Matches. */
    private final By abaPartidas = By.cssSelector("*[data-test=\"tab-matches\"]");

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Abre a página do torneio e espera que os separadores estejam visíveis. */
    public void abrirPagina() {
        driver.get(BASE_URL + CAMINHO_TORNEIO);
        wait.until(ExpectedConditions.visibilityOfElementLocated(abaOverview));
        pausa(1500);
    }

    /** Abre a lista de participantes. */
    public void abrirParticipantes() {
        clicar(abaParticipantes);
    }

    /** Abre o separador de visão geral (Overview). */
    public void abrirOverview() {
        clicar(abaOverview);
    }

    /** Abre o separador das partidas (Matches). */
    public void abrirPartidas() {
        clicar(abaPartidas);
    }

    /** @return o URL atual do browser */
    public String getUrlAtual() {
        return driver.getCurrentUrl();
    }

    /** @return true se o separador Overview estiver visível */
    public boolean overviewVisivel() {
        return driver.findElement(abaOverview).isDisplayed();
    }

    /** @return true se o separador Matches estiver visível */
    public boolean partidasVisivel() {
        return driver.findElement(abaPartidas).isDisplayed();
    }

    private void clicar(By localizador) {
        wait.until(ExpectedConditions.elementToBeClickable(localizador)).click();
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