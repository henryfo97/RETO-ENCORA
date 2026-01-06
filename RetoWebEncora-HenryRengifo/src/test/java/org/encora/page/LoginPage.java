package org.encora.page;

import org.encora.paths.LoginPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // CONSTRUCTOR OBLIGATORIO
    public LoginPage(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver no puede ser null en LoginPage");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean seDaClickEnLogoutParaVolverAIniciarSesion() {
        boolean output = false;
        try {
            esperar(3000);
            driver.findElement(LoginPath.LOGOUT_BUTTON).click();
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al dar click en el botón de cerrar sesion: " + e);
        }
        return output;
    }

    public boolean seVuelveALoguearConUsuarioY(String username, String password) {
        boolean output = false;
        try {
            esperar(3000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPath.USERNAMELOGIN_INPUT));

            driver.findElement(LoginPath.USERNAMELOGIN_INPUT).sendKeys(username);
            driver.findElement(LoginPath.PASSWORDLOGIN_INPUT).sendKeys(password);
            driver.findElement(LoginPath.LOGIN_BUTTON).click();
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al volver a loguear: " + e);
        }
        return output;
    }

    public boolean elInicioDeSesionDebeSerExitoso() {
        boolean output = false;
        try {
            esperar(3000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPath.ACCOUNTS_TABLE));
            System.out.println("Se valida el inicio de sesión correcta de la cuenta");
            output = true;
        } catch (Exception e) {
            Logger.getGlobal().log(Level.INFO, "Error al validar inicio de sesión de cuenta: " + e);
        }
        return output;
    }
}