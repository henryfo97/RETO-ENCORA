package org.encora.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.encora.step.LoginSteps;

public class LoginStepDefinition {

    private LoginSteps loginSteps = new LoginSteps();

    @And("se da click en logout para volver a iniciar sesion")
    public void seDaClickEnLogoutParaVolverAIniciarSesion() {
        loginSteps.seDaClickEnLogoutParaVolverAIniciarSesion();
    }

    @And("se vuelve a loguear con usuario {string} y {string}")
    public void seVuelveALoguearConUsuarioY(String username, String password) {
        loginSteps.seVuelveALoguearConUsuarioY(username,password);
    }

    @Then("el inicio de sesión debe ser exitoso")
    public void elInicioDeSesionDebeSerExitoso() {
        loginSteps.elInicioDeSesionDebeSerExitoso();
    }
}
