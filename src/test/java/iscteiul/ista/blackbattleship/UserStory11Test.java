package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 11: consultar o sistema de classificação Ranka.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 pagina;

    /** Inicializa o browser e o Page Object antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        pagina = new UserStory11(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: o jogador abre a página Ranka, percorre-a e volta ao topo.
     * Valida o URL, o título e a visibilidade do conteúdo.
     */
    @Test
    public void consultarSistemaRanka() {
        pagina.abrirPagina();
        assertTrue(pagina.getUrlAtual().contains("/en/blog/ranka"),
                "O URL deve corresponder à página Ranka");
        assertFalse(pagina.getTitulo().isBlank(),
                "A página deve ter título");
        assertTrue(pagina.corpoVisivel(),
                "O conteúdo da página deve estar visível");

        pagina.scrollParaOFim();
        pagina.scrollParaOTopo();
    }
}
