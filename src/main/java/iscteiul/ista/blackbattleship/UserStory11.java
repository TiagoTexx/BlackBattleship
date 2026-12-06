package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 11: consultar a página informativa do
 * sistema de classificação Ranka no site Papergames.
 */
public class UserStory11 {

    private static final String BASE_URL = "https://papergames.io";
    private static final String CAMINHO_RANKA = "/en/blog/ranka";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador do corpo da página. */
    private final By corpoPagina = By.tagName("body");

    /**
     * Cria o Page Object.
     *
     * @param driver o WebDriver já inicializado
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do sistema Ranka e espera que o conteúdo esteja visível. */
    public void abrirPagina() {
        driver.get(BASE_URL + CAMINHO_RANKA);
        wait.until(ExpectedConditions.visibilityOfElementLocated(corpoPagina));
        pausa(1500);
    }

    /** Faz scroll até ao fim da página. */
    public void scrollParaOFim() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight)");
        pausa(1500);
    }

    /** Faz scroll de volta ao topo da página. */
    public void scrollParaOTopo() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0)");
        pausa(1500);
    }

    /** @return o URL atual do browser */
    public String getUrlAtual() {
        return driver.getCurrentUrl();
    }

    /** @return o título da página */
    public String getTitulo() {
        return driver.getTitle();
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