package org.encora.page;

import org.encora.base.Constants;
import org.encora.paths.RegisterPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RegisterPage {

    private WebDriverWait wait;
    private WebDriver driver;

    // CONSTRUCTOR
    public RegisterPage(WebDriver driver) {

        if (driver == null) {
            throw new IllegalArgumentException("Driver no puede ser null");
        }
        this.driver = driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    private void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La espera fue interrumpida");
        }
    }

    public boolean seIngresaALaPaginaDeRegistroDeParabank(){
        boolean output = false;
        try {
            driver.get(Constants.BASE_URL);
            wait.until(ExpectedConditions.visibilityOfElementLocated(RegisterPath.REGISTER_TITLE));
            System.out.println("Titulo DE WEB validado");
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al abrir la página: " + e);
        }
        return output;
    }

    public boolean seIngresaElPrimerNombre(String firstname) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.FIRSTNAME_INPUT).sendKeys(firstname);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el primer nombre: " + e);
        }
        return output;
    }

    public boolean seIngresaElApellido(String lastname) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.LASTNAME_INPUT).sendKeys(lastname);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el apellido: " + e);
        }
        return output;
    }

    public boolean seIngresaLaDireccion(String address) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.ADDRESS_INPUT).sendKeys(address);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar la dirección: " + e);
        }
        return output;
    }

    public boolean seIngresaLaCiudad(String city) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.CITY_INPUT).sendKeys(city);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar la ciudad: " + e);
        }
        return output;
    }

    public boolean seIngresaElEstadoDeLaCiudad(String state) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.STATE_INPUT).sendKeys(state);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el estado: " + e);
        }
        return output;
    }

    public boolean seIngresaElZipCode(String zipcode) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.ZIPCODE_INPUT).sendKeys(zipcode);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el zip code: " + e);
        }
        return output;
    }

    public boolean seIngresaElTelefono(String phone) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.PHONE_INPUT).sendKeys(phone);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el teléfono: " + e);
        }
        return output;
    }

    public boolean seIngresaElSsn(String ssn) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.SSN_INPUT).sendKeys(ssn);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el SSN: " + e);
        }
        return output;
    }

    public boolean seIngresaElUsername(String username) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.USERNAME_INPUT).sendKeys(username);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar el username: " + e);
        }
        return output;
    }

    public boolean seIngresaLaClave(String password) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.PASSWORD_INPUT).sendKeys(password);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar la clave: " + e);
        }
        return output;
    }

    public boolean seIngresaLaClavePorSegundaVez(String confirmpass) {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.CONFIRMPASS_INPUT).sendKeys(confirmpass);
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al ingresar la confirmación de clave: " + e);
        }
        return output;
    }

    public boolean seDaClickEnElBotonDeRegistro() {
        boolean output = false;
        try {
            esperar(1000);
            driver.findElement(RegisterPath.REGISTER_BUTTON).click();
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al dar click en el botón de registro: " + e);
        }
        return output;
    }

    public boolean seValidaQueSeHayaCreadoLaCuentaCorrectamente() {
        boolean output = false;
        try {

            esperar(1000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(RegisterPath.WELCOMEMESSAGE_TEXT));
            System.out.println("Se valida la creación correcta de la cuenta");
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al validar creación de cuenta: " + e);
        }
        return output;
    }
}