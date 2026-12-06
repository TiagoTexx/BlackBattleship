package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 16: consultar os planos de subscrição.
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 planos;

    /** Inicializa o browser e o Page Object antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        planos = new UserStory16(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: o utilizador abre o plano Gruppo, segue a ligação "Remove ads"
     * e consulta o plano Plus.
     */
    @Test
    public void consultarPlanosDeSubscricao() {
        planos.abrirPlanoGruppo();
        assertTrue(planos.getUrlAtual().contains("/en/pricing/gruppo"),
                "Deve estar na página do plano Gruppo");

        planos.clicarRemoveAds();
        assertTrue(planos.getUrlAtual().contains("/en/pricing/plus"),
                "A ligação Remove ads deve levar ao plano Plus");

        planos.abrirPlanoPlus();
        assertTrue(planos.corpoVisivel(), "A página do plano Plus deve estar visível");
    }
}