package org.example.POM;

import org.openqa.selenium.By;

public class RegistrPOM {

    public final static By createNewAccountBtn =By.cssSelector("a[data-testid='open-registration-form-button']");
    public final static By errMsjWithBlankName =By.cssSelector("div[class='_5633 _5634 _53ij']");
    public final static By firstname =By.name("firstname");
    public final static By lastname =By.name("lastname");
    public final static By regEmail =By.name("reg_email__");
    public final static By regPass =By.name("reg_passwd__");
    public final static By signUpBtn =By.name("websubmit");
    public final static By month =By.id("month");
    public final static By day =By.id("day");
    public final static By year =By.id("year");

    // tagName[attributeName = 'value'] - cssSelector
    // //tagName[@attributeName = 'value'] - xapth
}
