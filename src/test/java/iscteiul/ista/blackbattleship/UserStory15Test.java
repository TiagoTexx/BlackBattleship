package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 15: navegar pela loja.
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 loja;

    /** Inicializa o browser e o Page Object antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loja = new UserStory15(driver);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário: o jogador abre a loja e visita as secções Coins, Emojis e
     * Monsters, voltando à loja depois de cada uma.
     */
    @Test
    public void navegarPelaLoja() {
        loja.abrirLoja();
        assertTrue(loja.getUrlAtual().contains("/en/shop"),
                "Deve estar na página da loja");

        loja.abrirCoins();
        assertTrue(loja.getUrlAtual().contains("/en/shop/virtual-coins"),
                "Deve abrir a secção de moedas virtuais");
        loja.voltarALoja();

        loja.abrirEmojis();
        assertFalse(loja.getUrlAtual().endsWith("/en/shop"),
                "Deve sair da página principal da loja ao abrir Emojis");
        loja.voltarALoja();

        loja.abrirMonsters();
        assertFalse(loja.getUrlAtual().endsWith("/en/shop"),
                "Deve sair da página principal da loja ao abrir Monsters");
        loja.voltarALoja();
    }
}