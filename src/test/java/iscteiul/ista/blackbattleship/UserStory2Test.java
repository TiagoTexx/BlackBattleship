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
 * Page Test Class correspondente ao cenário {@code UserStoryTest2} (US02).
 * Valida o fluxo de aceitação para iniciar uma partida rápida online.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2;

    /**
     * Inicializa o WebDriver Chrome, define a dimensão da janela gravada (1294x1392)
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1294, 1392));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory2 = new UserStory2(driver);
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
     * Executa os passos do cenário {@code UserStoryTest2}: abrir página, escolher jogo online,
     * preencher nickname e confirmar entrada na fila.
     *
     * @throws InterruptedException se a pausa de simulação humana for interrompida
     */
    @Test
    public void testUserStory2() throws InterruptedException {
        userStory2.openBattleshipPage();
        Thread.sleep(1000);

        userStory2.selectPlayOnline();
        Thread.sleep(1000);

        userStory2.enterNickname("nik");
        Thread.sleep(800);

        userStory2.confirmQueueEntry();
        Thread.sleep(2000);

        assertTrue(userStory2.isOnlineMatchScreenDisplayed(),
                "O ecrã de fila para partida rápida online deve estar visível.");
    }
}