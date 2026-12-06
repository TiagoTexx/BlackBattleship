package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class correspondente ao cenário {@code UserStoryTest4} (US04).
 * Valida a criação de uma sala privada e a geração do respetivo link de convite.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4;

    /**
     * Inicializa o WebDriver Chrome, define a dimensão da janela gravada (1294x1392)
     * e instancia a Page Object Class antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1294, 1392));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory4 = new UserStory4(driver);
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
     * Executa os passos do cenário {@code UserStoryTest4}: abrir página, escolher jogar com amigo,
     * inserir nickname, confirmar criação da sala e validar o link de convite.
     *
     * @throws InterruptedException se a pausa de simulação humana for interrompida
     */
    @Test
    public void testUserStory4() throws InterruptedException {
        userStory4.openBattleshipPage();
        Thread.sleep(1000);

        userStory4.selectPlayWithFriend();
        Thread.sleep(1000);

        userStory4.enterNickname("nik");
        Thread.sleep(800);

        userStory4.confirmCreatePrivateRoom();
        Thread.sleep(1500);

        String inviteLink = userStory4.clickAndGetInviteLink();
        Thread.sleep(1000);

        assertNotNull(inviteLink, "O link de convite não deve ser nulo.");
        assertTrue(inviteLink.contains("papergames.io/en/r/"),
                "O link gerado deve corresponder a uma sala privada do Papergames.");
    }
}
