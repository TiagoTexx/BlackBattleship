package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitacao para a US03 (Jogar contra um robot).
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3;

    /**
     * Inicializa o browser Chrome e abre a pagina da Batalha Naval antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://papergames.io/en/battleship");
        userStory3 = new UserStory3(driver);
    }

    /**
     * Encerra o browser apos a execucao do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o inicio de uma partida de Batalha Naval contra o robot em modo visitante.
     */
    @Test
    public void userStoryTest3() {
        userStory3.aceitarCookiesSeExistir();
        userStory3.selecionarJogarContraRobot();
        userStory3.preencherNicknameVisitante("Jogador129759");
        userStory3.submeterNickname();

        assertTrue(userStory3.isPartidaContraRobotIniciada(),
                "A partida contra o robot deveria iniciar e apresentar o ecra de tabuleiro.");
    }
}