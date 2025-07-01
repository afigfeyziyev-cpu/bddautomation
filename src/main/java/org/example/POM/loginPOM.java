package org.example.POM;

import org.openqa.selenium.By;

public class loginPOM {


    public final static By username =By.name("email");
    public final static By password =By.id("pass");
    public final static By loginBtn =By.name("login");
    public final static By errorMsj =By.cssSelector("div[class=_9ay7]");

}
