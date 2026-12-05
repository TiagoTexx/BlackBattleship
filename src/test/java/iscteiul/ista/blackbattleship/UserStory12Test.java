package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes de aceitacao para a US12 (Consultar historico de partidas de Batalha Naval).
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 userStory12;

    /**
     * Configura o browser Chrome e abre a pagina de historico filtrada por Batalha Naval.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://papergames.io/en/match-history?gameType=Battleships");
        userStory12 = new UserStory12(driver);
    }

    /**
     * Fecha o browser apos a execucao do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que, ao aceder ao historico de partidas sem autenticacao, o sistema informa o utilizador.
     */
    @Test
    public void userStoryTest12() {
        userStory12.aceitarCookiesSeExistir();

        assertEquals("You are not authenticated", userStory12.obterTituloHistorico(),
                "Sem sessao iniciada, a pagina de historico deveria apresentar 'You are not authenticated'.");
    }
}