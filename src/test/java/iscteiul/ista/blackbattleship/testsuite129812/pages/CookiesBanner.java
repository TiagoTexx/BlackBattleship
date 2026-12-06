package iscteiul.ista.blackbattleship.testsuite129812.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

/** Aceita o banner de consentimento de cookies, caso exista. */
public class CookiesBanner {

    private static final SelenideElement BOTAO = $(".fc-cta-consent");

    /** Clica em aceitar se o banner estiver visível. */
    public static void aceitar() {
        if (BOTAO.exists() && BOTAO.isDisplayed()) {
            BOTAO.click();
        }
    }
}