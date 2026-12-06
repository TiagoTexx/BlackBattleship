package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 10: visualizar os detalhes de um torneio.
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 pagina;

    /** Inicializa o browser e o Page Object antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        pagina = new UserStory10(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: o utilizador abre a página de um torneio e navega pelos
     * separadores de participantes, visão geral e partidas.
     */
    @Test
    public void visualizarDetalhesDoTorneio() {
        pagina.abrirPagina();
        assertTrue(pagina.getUrlAtual().contains("/en/t/N5NU-K4q1"),
                "O URL deve corresponder à página do torneio");

        pagina.abrirParticipantes();
        pagina.abrirOverview();
        assertTrue(pagina.overviewVisivel(), "O separador Overview deve estar visível");

        pagina.abrirPartidas();
        assertTrue(pagina.partidasVisivel(), "O separador Matches deve estar visível");
    }
}