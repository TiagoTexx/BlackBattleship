package iscteiul.ista.blackbattleship.testsuite129812.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da loja (Shop). */
public class UserStory15Page {

    private final SelenideElement coins = $(By.linkText("Coins"));
    private final SelenideElement emojis = $("img[alt='Emojis']");
    private final SelenideElement monsters = $("img[alt='Monsters']");
    private final SelenideElement breadcrumbLoja = $(".xng-breadcrumb-link");

    /** Abre a loja. */
    public UserStory15Page abrir() {
        open("/en/shop");
        CookiesBanner.aceitar();
        coins.shouldBe(visible);
        return this;
    }

    /** Abre a secção das moedas virtuais. */
    public UserStory15Page abrirCoins() {
        coins.click();
        return this;
    }

    /** Abre a secção dos emojis. */
    public UserStory15Page abrirEmojis() {
        emojis.click();
        return this;
    }

    /** Abre a secção dos monstros. */
    public UserStory15Page abrirMonsters() {
        monsters.click();
        return this;
    }

    /** Volta à loja pelo breadcrumb. */
    public UserStory15Page voltarALoja() {
        breadcrumbLoja.click();
        coins.shouldBe(visible);
        return this;
    }
}