package org.encora.paths;

import org.openqa.selenium.By;

public class LoginPath {
    public static final By LOGOUT_BUTTON = By.xpath("//a[contains(.,'Log Out')]");
    public static final By USERNAMELOGIN_INPUT = By.name("username");
    public static final By PASSWORDLOGIN_INPUT = By.name("password");
    public static final By LOGIN_BUTTON = By.xpath("//input[@class='button']");
    public static final By ACCOUNTS_TABLE = By.id("showOverview");
}
