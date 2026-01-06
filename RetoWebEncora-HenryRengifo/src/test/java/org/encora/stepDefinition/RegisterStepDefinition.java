package org.encora.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.encora.step.RegisterSteps;


public class RegisterStepDefinition {

    public RegisterSteps registerSteps = new RegisterSteps();

    @Given("se ingresa a la página de registro de Parabank")
    public void seIngresaALaPaginaDeRegistroDeParabank() {
        registerSteps.seIngresaALaPaginaDeRegistroDeParabank();
    }

    @When("se ingresa el primer nombre {string}")
    public void seIngresaElPrimerNombre(String firstname) {
        registerSteps.seIngresaElPrimerNombre(firstname);
    }

    @And("se ingresa el apellido {string}")
    public void seIngresaElApellido(String lastname) {
        registerSteps.seIngresaElApellido(lastname);
    }

    @And("se ingresa la direccion {string}")
    public void seIngresaLaDireccion(String address) {
        registerSteps.seIngresaLaDireccion(address);
    }

    @And("se ingresa la ciudad {string}")
    public void seIngresaLaCiudad(String city) {
        registerSteps.seIngresaLaCiudad(city);
    }

    @And("se ingresa el estado de la ciudad {string}")
    public void seIngresaElEstadoDeLaCiudad(String state) {
        registerSteps.seIngresaElEstadoDeLaCiudad(state);
    }

    @And("se ingresa el zip code {string}")
    public void seIngresaElZipCode(String zipcode) {
        registerSteps.seIngresaElZipCode(zipcode);
    }

    @And("se ingresa el telefono {string}")
    public void seIngresaElTelefono(String phone) {
        registerSteps.seIngresaElTelefono(phone);
    }

    @And("se ingresa el ssn {string}")
    public void seIngresaElSsn(String ssn) {
        registerSteps.seIngresaElSsn(ssn);
    }

    @And("se ingresa el username {string}")
    public void seIngresaElUsername(String username) {
        registerSteps.seIngresaElUsername(username);
    }

    @And("se ingresa la clave {string}")
    public void seIngresaLaClave(String password) {
        registerSteps.seIngresaLaClave(password);
    }

    @And("se ingresa la clave por segunda vez {string}")
    public void seIngresaLaClavePorSegundaVez(String confirmpass) {
        registerSteps.seIngresaLaClavePorSegundaVez(confirmpass);
    }

    @And("se da click en el boton de registro")
    public void seDaClickEnElBotonDeRegistro() {
        registerSteps.seDaClickEnElBotonDeRegistro();
    }

    @And("se valida que se haya creado la cuenta correctamente")
    public void seValidaQueSeHayaCreadoLaCuentaCorrectamente() {
        registerSteps.seValidaQueSeHayaCreadoLaCuentaCorrectamente();
    }

}