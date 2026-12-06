package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class correspondente ao cenário {@code UserStoryTest6} (US06).
 * Valida a execução de disparos na grelha adversária contra o robot.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 userStory6;

    /**
     * Inicializa o WebDriver Chrome, define a dimensão da janela gravada (1294x1392)
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1294, 1392));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory6 = new UserStory6(driver);
    }

    /**
     * Fecha a janela do navegador e encerra a sessão do WebDriver após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa os passos do cenário {@code UserStoryTest6}: abrir página, iniciar partida contra o robot
     * e efetuar disparos nas células (3,3) e (4,4) da grelha adversária.
     *
     * @throws InterruptedException se a pausa de simulação humana for interrompida
     */
    @Test
    public void testUserStory6() throws InterruptedException {
        userStory6.openBattleshipPage();
        Thread.sleep(1000);

        userStory6.startMatchAgainstRobot("nik");
        Thread.sleep(2000);

        userStory6.fireAtCell33();
        Thread.sleep(2000);

        userStory6.fireAtCell44();
        Thread.sleep(1500);

        assertTrue(userStory6.isBoardActive(),
                "O tabuleiro de jogo deve continuar ativo após os disparos.");
    }
}