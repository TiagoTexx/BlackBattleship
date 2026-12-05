package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes de aceitacao para a US07 (Consultar guia e regras do jogo).
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7;

    /**
     * Configura o browser Chrome e navega para a pagina de guias de jogo antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://papergames.io/docs/game-guides/");
        userStory7 = new UserStory7(driver);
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
     * Verifica que a pagina de guias e regras carrega com o titulo Game Guides.
     */
    @Test
    public void userStoryTest7() {
        userStory7.aceitarCookiesSeExistir();

        assertEquals("Game Guides", userStory7.obterTituloPagina(),
                "O titulo principal da pagina de guias deveria ser 'Game Guides'.");
    }
}