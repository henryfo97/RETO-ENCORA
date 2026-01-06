package org.encora.step;

import org.encora.base.Hooks;
import org.encora.page.RegisterPage;
import org.junit.Assert;


public class RegisterSteps {

    private RegisterPage registerPage;

    private RegisterPage getRegisterPage() {
        if (registerPage == null) {
            registerPage = new RegisterPage(Hooks.getDriver());
        }
        return registerPage;
    }

    public void seIngresaALaPaginaDeRegistroDeParabank() {
        boolean resultado = getRegisterPage().seIngresaALaPaginaDeRegistroDeParabank();
        Assert.assertTrue("No se pudo ingresar a la página de registro", resultado);
    }

    public void seIngresaElPrimerNombre(String firstname) {
        boolean resultado = getRegisterPage().seIngresaElPrimerNombre(firstname);
        Assert.assertTrue("No se pudo ingresar el primer nombre", resultado);
    }

    public void seIngresaElApellido(String lastname) {
        boolean resultado = getRegisterPage().seIngresaElApellido(lastname);
        Assert.assertTrue("No se pudo ingresar el apellido", resultado);
    }

    public void seIngresaLaDireccion(String address) {
        boolean resultado = getRegisterPage().seIngresaLaDireccion(address);
        Assert.assertTrue("No se pudo ingresar la dirección", resultado);
    }

    public void seIngresaLaCiudad(String city) {
        boolean resultado = getRegisterPage().seIngresaLaCiudad(city);
        Assert.assertTrue("No se pudo ingresar la ciudad", resultado);
    }

    public void seIngresaElEstadoDeLaCiudad(String state) {
        boolean resultado = getRegisterPage().seIngresaElEstadoDeLaCiudad(state);
        Assert.assertTrue("No se pudo ingresar el estado", resultado);
    }

    public void seIngresaElZipCode(String zipcode) {
        boolean resultado = getRegisterPage().seIngresaElZipCode(zipcode);
        Assert.assertTrue("No se pudo ingresar el código postal", resultado);
    }

    public void seIngresaElTelefono(String phone) {
        // CORREGIDO: Antes estabas llamando a 'seIngresaElPrimerNombre' aquí por error
        boolean resultado = getRegisterPage().seIngresaElTelefono(phone);
        Assert.assertTrue("No se pudo ingresar el teléfono", resultado);
    }

    public void seIngresaElSsn(String ssn) {
        boolean resultado = getRegisterPage().seIngresaElSsn(ssn);
        Assert.assertTrue("No se pudo ingresar el SSN", resultado);
    }

    public void seIngresaElUsername(String username) {
        boolean resultado = getRegisterPage().seIngresaElUsername(username);
        Assert.assertTrue("No se pudo ingresar el usuario", resultado);
    }

    public void seIngresaLaClave(String password) {
        boolean resultado = getRegisterPage().seIngresaLaClave(password);
        Assert.assertTrue("No se pudo ingresar la clave", resultado);
    }

    public void seIngresaLaClavePorSegundaVez(String confirmpass) {
        boolean resultado = getRegisterPage().seIngresaLaClavePorSegundaVez(confirmpass);
        Assert.assertTrue("No se pudo confirmar la clave", resultado);
    }

    public void seDaClickEnElBotonDeRegistro() {
        boolean resultado = getRegisterPage().seDaClickEnElBotonDeRegistro();
        Assert.assertTrue("No se pudo dar click en el botón de registro", resultado);
    }

    public void seValidaQueSeHayaCreadoLaCuentaCorrectamente() {
        boolean resultado = getRegisterPage().seValidaQueSeHayaCreadoLaCuentaCorrectamente();
        Assert.assertTrue("No se validó la creación correcta de la cuenta", resultado);
    }
}