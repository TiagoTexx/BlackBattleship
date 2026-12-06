package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest9} (US09).
 * Encapsula os localizadores CSS e as operações para aceder à secção "My tournaments".
 */
public class UserStory9 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** URL da página de consulta dos torneios do utilizador. */
    private static final String MY_TOURNAMENTS_URL = "https://papergames.io/en/t/my-tournaments";

    /** Localizador do contentor principal da secção de torneios. */
    private final By mainContent = By.cssSelector("main");

    /**
     * Construtor da Page Object Class {@code UserStory9}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a página de consulta dos meus torneios.
     */
    public void openMyTournamentsPage() {
        driver.get(MY_TOURNAMENTS_URL);
    }

    /**
     * Acede e clica no conteúdo principal da página de torneios.
     */
    public void clickMainContent() {
        WebElement mainElement = wait.until(ExpectedConditions.visibilityOfElementLocated(mainContent));
        mainElement.click();
    }

    /**
     * Obtém o URL atual apresentado no navegador.
     *
     * @return URL atual da página
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Verifica se o contentor principal da página de torneios está visível.
     *
     * @return {@code true} se o elemento {@code main} estiver visível
     */
    public boolean isMainContentDisplayed() {
        WebElement mainElement = wait.until(ExpectedConditions.visibilityOfElementLocated(mainContent));
        return mainElement.isDisplayed();
    }
}