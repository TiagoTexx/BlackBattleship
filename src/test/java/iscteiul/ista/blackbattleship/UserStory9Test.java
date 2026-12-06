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
 * Page Test Class correspondente ao cenário {@code UserStoryTest9} (US09).
 * Valida o acesso e visualização da página "My tournaments".
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStory9;

    /**
     * Inicializa o WebDriver Chrome, define a dimensão da janela gravada (1294x1392)
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1294, 1392));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory9 = new UserStory9(driver);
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
     * Executa os passos do cenário {@code UserStoryTest9}: abrir a página de torneios
     * e interagir com o conteúdo principal.
     *
     * @throws InterruptedException se a pausa de simulação humana for interrompida
     */
    @Test
    public void testUserStory9() throws InterruptedException {
        userStory9.openMyTournamentsPage();
        Thread.sleep(1500);

        userStory9.clickMainContent();
        Thread.sleep(1000);

        assertTrue(userStory9.getCurrentUrl().contains("/t/my-tournaments"),
                "O URL deve corresponder à secção My tournaments.");
        assertTrue(userStory9.isMainContentDisplayed(),
                "O conteúdo principal da página de torneios deve estar visível.");
    }
}