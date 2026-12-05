package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitacao para a US01 (Definir nome de utilizador / nickname).
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1;

    /**
     * Configura o browser Chrome e acede a pagina principal da Batalha Naval antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://papergames.io/en/battleship");
        userStory1 = new UserStory1(driver);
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
     * Testa a definicao de um nickname valido ao iniciar uma partida contra o robot.
     */
    @Test
    public void userStoryTest1() {
        userStory1.aceitarCookiesSeExistir();
        userStory1.clicarPlayVsRobot();
        userStory1.inserirNickname("Aluno129759");
        userStory1.confirmarNickname();

        assertTrue(userStory1.isEcraJogoVisivel(),
                "O ecra de jogo deveria ser apresentado apos confirmar o nickname.");
    }
}
