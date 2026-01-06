package org.encora.paths;

import org.openqa.selenium.By;

public class RegisterPath {
    public static final By REGISTER_TITLE = By.xpath("//h1[contains(.,'Signing up is easy!')]");
    public static final By FIRSTNAME_INPUT = By.id("customer.firstName");
    public static final By LASTNAME_INPUT = By.id("customer.lastName");
    public static final By ADDRESS_INPUT = By.id("customer.address.street");
    public static final By CITY_INPUT = By.id("customer.address.city");
    public static final By STATE_INPUT = By.id("customer.address.state");
    public static final By ZIPCODE_INPUT = By.id("customer.address.zipCode");
    public static final By PHONE_INPUT = By.id("customer.phoneNumber");
    public static final By SSN_INPUT = By.id("customer.ssn");
    public static final By USERNAME_INPUT = By.id("customer.username");
    public static final By PASSWORD_INPUT = By.id("customer.password");
    public static final By CONFIRMPASS_INPUT = By.id("repeatedPassword");
    public static final By REGISTER_BUTTON = By.xpath("//td//input[@class='button']");
    public static final By WELCOMEMESSAGE_TEXT = By.xpath("//p[contains(.,'Your account was created successfully. You are now logged in.')]");

}
