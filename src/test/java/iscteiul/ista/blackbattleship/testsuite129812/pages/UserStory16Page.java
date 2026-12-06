package iscteiul.ista.blackbattleship.testsuite129812.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/** Page Object das páginas de planos de subscrição. */
public class UserStory16Page {

    private final SelenideElement corpo = $("body");
    private final SelenideElement linkRemoveAds = $(By.linkText("Remove ads"));

    /** Abre o plano Gruppo. */
    public UserStory16Page abrirGruppo() {
        open("/en/pricing/gruppo");
        CookiesBanner.aceitar();
        corpo.shouldBe(visible);
        return this;
    }

    /** Clica em "Remove ads". */
    public UserStory16Page clicarRemoveAds() {
        linkRemoveAds.click();
        return this;
    }

    /** Abre o plano Plus. */
    public UserStory16Page abrirPlus() {
        open("/en/pricing/plus");
        corpo.shouldBe(visible);
        return this;
    }
}