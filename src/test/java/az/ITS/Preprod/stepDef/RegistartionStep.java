package az.ITS.Preprod.stepDef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import static az.ITS.Preprod.DriverUtils.DriverUtils.getDriver;
import static az.ITS.Preprod.enums.ExpectedConditionsTypes.*;
import static org.example.POM.RegistrPOM.*;

public class RegistartionStep extends BaseMethods {

    @When("the user click the create new account btn")
    public void theUserClickTheCreateNewAccountBtn() {

        explicitlyWait(13, createNewAccountBtn, CLICKABLE);
        getWebElement(createNewAccountBtn).click();

    }

    @And("the user leaves the {string} and {string} fields empty")
    public void theUserLeavesTheFirstNameAndLastNameFieldsEmpty(String text1,String text2 ) {
        explicitlyWait(13, firstname, VISIBLE);
        getWebElement(firstname).sendKeys(text1);
        getWebElement(lastname).sendKeys(text2);

    }

    @And("selects birthdate as {string}")
    public void selectsBirthdateAs(String date) {
        // Jun 30 2025
        String[] fullDate = date.split(" ");
        //{Jun,30,2025}

        String birthDay = fullDate[1];
        String birthMonth = fullDate[0];
        String birthYear = fullDate[2];

        Select selectMonth = new Select(getWebElement(month));
        selectMonth.selectByVisibleText(birthMonth);

        Select selectDay = new Select(getWebElement(day));
        selectDay.selectByVisibleText(birthDay);

        Select selectYear = new Select(getWebElement(year));
        selectYear.selectByVisibleText(birthYear);


    }

    @And("selects gender as {string}")
    public void selectsGenderAs(String gender) {

        if (!gender.isEmpty()) {
            explicitlyWait(13, By.xpath("//*[text()='" + gender + "']"), VISIBLE);
            getWebElement(By.xpath("//*[text()='" + gender + "']")).click();
        }
    }

    @And("enters {string} in the mobile number or email field")
    public void entersInTheMobileNumberOrEmailField(String gamil) {
        getWebElement(regEmail).sendKeys(gamil);

    }

    @And("enters {string} in the new password field")
    public void entersInTheNewPasswordField(String regPassword) {
        getWebElement(regPass).sendKeys(regPassword);


    }

    @And("clicks the {string} button")
    public void clicksTheButton(String arg0) {
        getWebElement(signUpBtn).click();

    }

    @Then("the user should see an error message saying {string}")
    public void theUserShouldSeeAnErrorMessageSaying(String arg0) {
        explicitlyWait(13, errMsjWithBlankName, VISIBLE);
        Assert.assertEquals(arg0, getWebElement(errMsjWithBlankName).getText());
    }

    @And("{int} seconds wait")
    public void secondsWait(int arg0) throws InterruptedException {
        wait(arg0);
    }

    @Given("the user is on the Facebook Home page")
    public void theUserIsOnTheFacebookHomePage() {
        getDriver().get("https://www.facebook.com/");
    }


}
