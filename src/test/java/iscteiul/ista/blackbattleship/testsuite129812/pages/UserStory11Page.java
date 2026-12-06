package iscteiul.ista.blackbattleship.testsuite129812.pages;


import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.UserStory11;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da página informativa do sistema Ranka. */
public class UserStory11Page {

    private final SelenideElement corpo = $("body");

    /** Abre a página Ranka. */
    public UserStory11Page abrir() {
        open("/en/blog/ranka");
        CookiesBanner.aceitar();
        corpo.shouldBe(visible);
        return this;
    }

    /** Faz scroll até ao fim da página. */
    public UserStory11Page scrollParaOFim() {
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
        return this;
    }

    /** Faz scroll até ao topo da página. */
    public UserStory11Page scrollParaOTopo() {
        executeJavaScript("window.scrollTo(0, 0)");
        return this;
    }
}