package org.encora.step;

import org.encora.base.Hooks;
import org.encora.page.LoginPage;
import org.junit.Assert;

public class LoginSteps {

    private LoginPage loginPage;

    private LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(Hooks.getDriver());
        }
        return loginPage;
    }

    public void seDaClickEnLogoutParaVolverAIniciarSesion() {
        Assert.assertTrue(getLoginPage().seDaClickEnLogoutParaVolverAIniciarSesion());
    }

    public void seVuelveALoguearConUsuarioY(String username, String password) {
        Assert.assertTrue(getLoginPage().seVuelveALoguearConUsuarioY(username, password));
    }

    public void elInicioDeSesionDebeSerExitoso() {
        Assert.assertTrue(getLoginPage().elInicioDeSesionDebeSerExitoso());
    }
}