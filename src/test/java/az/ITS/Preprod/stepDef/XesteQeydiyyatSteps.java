package az.ITS.Preprod.stepDef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.sl.In;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static az.ITS.Preprod.DriverUtils.DriverUtils.driver;
import static az.ITS.Preprod.DriverUtils.DriverUtils.getDriver;
import static az.ITS.Preprod.enums.ExpectedConditionsTypes.*;
import static org.example.POM.XesteQeydiyyatPOM.*;
import static org.junit.Assert.assertEquals;


public class XesteQeydiyyatSteps extends BaseMethods {


    @When("the user opens the patient registration system")
    public void theUserOpensThePatientRegistrationSystem() {

        explicitlyWait(40, icbariLogo, VISIBLE);

    }


    @And("the user enters username {string} and password {string}")
    public void theUserEntersUsernameAndPassword(String arg0, String arg1) {
        getWebElement(username).sendKeys(arg0);
        getWebElement(password).sendKeys(arg1);

    }

    @Given("the user go to the {string}")
    public void theUserGoToThe(String url) {

        getDriver().get(url);
    }

    @And("the user clicks the login button")
    public void theUserClicksTheLoginButton() {

        getWebElement(loginButtonImg).click();

    }

    @And("the user opens the menu")
    public void theUserOpensTheMenuAndClicks() {
        explicitlyWait(40, chevronClosed, VISIBLE);
        getWebElement(chevronClosed).click();

    }

    @Then("the user verify the success login")
    public void theUserVerifyTheSuccessLogin() {
        explicitlyWait(40, loadingIcon, INVISIBLE);
        assertEquals("Zahid Abbasov", getWebElement(userProfile).getText());
    }

    @And("the user clicks the hospital link")
    public void theUserClicksTheHospitalLink() {
        explicitlyWait(40, hospitalLink, VISIBLE);
        getWebElement(hospitalLink).click();
    }

    @Then("the user open the patient registration form")
    public void theUserOpenThePatientRegistrationForm() {
        explicitlyWait(40,loadingIcon,VISIBLE);
        explicitlyWait(40, finNo, INVISIBLE);
        Assert.assertEquals("Ana Ekran - Xəstə Qeydiyyatı", getDriver().getTitle());

    }

    @And("the user enters invalid FIN NO as {string}")
    public void theUserEntersInvalidFINNOAs(String arg0) {
        explicitlyWait(30, loadingIcon, INVISIBLE);
        getWebElement(finNo).sendKeys(arg0);
    }

    @And("the user presses the Enter key")
    public void theUserPressesTheEnterKey() {
        explicitlyWait(30, loadingIcon, INVISIBLE);
        getWebElement(finNo).sendKeys(Keys.ENTER);
    }

    @Then("the user should see the warning message {string}")
    public void theUserShouldSeeTheWarningMessage(String arg0) {
        explicitlyWait(40, finNoerrormsg, VISIBLE);
        Assert.assertEquals(arg0, getWebElement(finNoerrormsg).getText());
    }


    @And("the user clicks the dropdown toggle to open the {string} selection list")
    public void theUserClicksTheDropdownToggleToOpenTheSelectionList(String arg0) {
        getWebElement(dropdownIcon).click();
    }

    @And("the user selects {string} from the {string} selection section")
    public void theUserSelectsFromTheSelectionSection(String arg0, String arg1) {
        getWebElement(ecnebi).click();
    }

    @And("the user enters {string} into the FIN NO field")
    public void theUserEntersIntoTheFINNOField(String arg0) {
        getWebElement(finNo).sendKeys(arg0);
    }

    @And("the user chooses {string} from the {string} dropdown menu")
    public void theUserChoosesFromTheDropdownMenu(String arg0, String arg1) {

        getWebElement(bmtqacqin).click();
    }

    @And("the user selects {string} from the {string} dropdown list")
    public void theUserSelectsMOMFromTheCitizenTypeDropdownList() {
        getWebElement(mom).click();
    }

    @And("the user clicks the {string} button")
    public void theUserClicksTheButton(String arg0) {
        explicitlyWait(40, loadingIcon, INVISIBLE);
        getWebElement(xesteaxtarbutton).click();
    }


    @And("the user leaves the entire field blank")
    public void theUserLeavesTheEntireFieldBlank() {
        explicitlyWait(10, name, VISIBLE);
        getWebElement(name).sendKeys(Keys.ENTER);
    }

    @Then("the user should be shown a warning message {string}")
    public void theUserShouldBeShownAWarningMessage(String arg0) {
        explicitlyWait(10, xesteaxtarerrormsg, VISIBLE);
        getWebElement(xesteaxtarerrormsg);
    }

    @And("the user opens patient registration form")
    public void userOpensPatientRegistrationForm() {
        explicitlyWait(10, name, VISIBLE);
        getWebElement(name);
    }

    @And("the user enters {string} into the name field")
    public void theUserEntersIntoTheNameField(String arg0) {
        explicitlyWait(10, name, VISIBLE);
        getWebElement(name).sendKeys(arg0);
    }

    @Then("Then the user should see the warning message {string} on the screen.")
    public void thenTheUserShouldSeeTheWarningMessageOnTheScreen(String arg0) {
        explicitlyWait(10, soyadboserrormsg, CLICKABLE);
        getWebElement(soyadboserrormsg);
    }


    @And("the user types {string} in the last name field")
    public void theUserTypesInTheLastNameField(String arg0) {
        explicitlyWait(10, surname, VISIBLE);
        getWebElement(surname).sendKeys(arg0);
    }

    @And("the user double-clicks on the patient information that opens")
    public void theUserDoubleClicksOnThePatientInformationThatOpens() {
        explicitlyWait(10, xestemelumati, VISIBLE);
        Actions actions = new Actions(driver);
        actions.doubleClick(getWebElement(xestemelumati)).perform();
    }

    @Then("the user confirms that the patient's information has been completely copied")
    public void theUserConfirmsThatThePatientSInformationHasBeenCompletelyCopied() {
        explicitlyWait(30,loadingIcon,INVISIBLE);
        getWebElement(finNo);
    }

    @And("the user leaves the patient information fields empty")
    public void theUserLeavesThePatientInformationFieldsEmpty() {
        getWebElement(finNo);
    }

    @And("the user clicks the {string} button or presses the fn+F{int} shortcut key")
    public void theUserClicksTheButtonOrPressesTheAltFShortcutKey(String arg0, int arg1) throws InterruptedException {
        explicitlyWait(60, loadingIcon, INVISIBLE);
        getWebElement(yenimuayinef3).click();
    }

    @Then("the user sees the error message {string} on the screen")
    public void theUserSeesTheErrorMessageOnTheScreen(String arg0) {
        explicitlyWait(60, errormsgf3, VISIBLE);
        getWebElement(errormsgf3);
    }

    @And("the user presses the {string} button or fn+F{int}")
    public void theUserPressesTheButtonOrFnF(String arg0, Integer fnNumber) throws InterruptedException {
        explicitlyWait(20, loadingIcon, INVISIBLE);
        explicitlyWait(20, yenumuayinef2, VISIBLE);
        getWebElement(yenumuayinef2).click();
    }


    @And("the user presses the {string} button")
    public void theUserPressesTheButton(String arg0) {
        explicitlyWait(60,loadingIcon,INVISIBLE);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("x-mask")));


        explicitlyWait(60, yenimuayinef3, CLICKABLE);
        getWebElement(yenimuayinef3).click();
    }

    @And("the user closes the pop-up window")
    public void theUserClosesThePopUpWindow() throws InterruptedException {
        Thread.sleep(3000);
        explicitlyWait(60, loadingIcon, INVISIBLE);
        Thread.sleep(3000);
        getWebElement(baglaButton1).click();
    }

    @And("the user opens the doctor list")
    public void theUserOpensTheDoctorList() throws InterruptedException {
        Thread.sleep(3000);
        explicitlyWait(60, hekimsiyahisi1, CLICKABLE);
        Thread.sleep(3000);
        getWebElement(hekimsiyahisi1).sendKeys("Həkim");
    }

    @And("the user chooses any doctor")
    public void theUserChoosesAnyDoctor() throws InterruptedException {
        Thread.sleep(3000);
        explicitlyWait(60, hekimkardioloq, CLICKABLE);
        Thread.sleep(3000);
        getWebElement(hekimkardioloq).click();
    }

    @Then("the user confirms that there are no changes on the screen.")
    public void theUserConfirmsThatThereAreNoChangesOnTheScreen() {
        getWebElement(yenumuayinef2);
    }

    @And("the user opens the stove list")
    public void theUserOpensTheStoveList() throws InterruptedException {
        Thread.sleep(3000);
        explicitlyWait(60, sobesiyahisi, CLICKABLE);
        Thread.sleep(3000);
        getWebElement(sobesiyahisi).sendKeys("Terapiya Poliklinika - Əfəndiyeva Aybəniz  Mədhat");
    }

    @And("the user selects any stove")
    public void theUserSelectsAnyStove() throws InterruptedException {
        explicitlyWait(10, sobeSecimi, CLICKABLE);
        getWebElement(sobeSecimi).click();
    }

    @Then("the user confirms that the inspection has been added")
    public void theUserConfirmsThatTheInspectionHasBeenAdded() {
        explicitlyWait(10, loadingIcon, INVISIBLE);
        explicitlyWait(10, finNo, VISIBLE);
        getWebElement(finNo);
    }

    @And("the user selects the appropriate oven")
    public void theUserSelectsTheAppropriateOven() throws InterruptedException {
//        explicitlyWait(20, loadingIcon, INVISIBLE);
//        explicitlyWait(20, cardiologyRow, CLICKABLE);
//        getWebElement(cardiologyRow).click();
//        explicitlyWait(40,cardiologyRow2,VISIBLE);
//        getWebElement(cardiologyRow2);
        explicitlyWait(20, loadingIcon, INVISIBLE);
        Thread.sleep(3000);
        explicitlyWait(20, cardiologyRow, CLICKABLE);
        Thread.sleep(3000);
        try {
            getWebElement(cardiologyRow).click();
        } catch (StaleElementReferenceException e) {
            Thread.sleep(1000);
            getWebElement(cardiologyRow).click();
        }

    }

    @And("the user clicks on the {string} button")
    public void theUserClicksOnTheButton(String arg0) {
        explicitlyWait(20, loadingIcon, INVISIBLE);
        explicitlyWait(20, xidmetgirisi, CLICKABLE);
        getWebElement(xidmetgirisi).click();
    }

    @And("the user searches for the appropriate service in the pop-up window")
    public void theUserSearchesForTheAppropriateServiceInThePopUpWindow() {
        explicitlyWait(20, loadingIcon, INVISIBLE);
        explicitlyWait(20, xidmetadi, VISIBLE);
        getWebElement(xidmetadi).sendKeys("EKQ");
    }

    @And("the user adds one of the options")
    public void theUserAddsOneOfTheOptions() {
        explicitlyWait(20, loadingIcon, INVISIBLE);
        explicitlyWait(20, xidmetEKQ, CLICKABLE);
        getWebElement(xidmetEKQ).click();
    }

    @And("the user finally clicks {string}")
    public void theUserFinallyClicks(String arg0) {
        explicitlyWait(20, loadingIcon, INVISIBLE);
        explicitlyWait(20, xidmetelavebutton, CLICKABLE);
        getWebElement(xidmetelavebutton).click();
    }

    @Then("the user tests whether the service was successfully added")
    public void theUserTestsWhetherTheServiceWasSuccessfullyAdded() {
        explicitlyWait(40, muracietsebeti, VISIBLE);
        System.out.println(getWebElement(muracietsebeti).getText());

        Assert.assertEquals("Yadda saxlama əməliyyatı uğurla tamamlandı", getWebElement(muracietsebeti).getText());
    }

    @And("the user finds the cardiology department")
    public void theUserFindsTheCardiologyDepartment() {
        explicitlyWait(40,loadingIcon,INVISIBLE);
        explicitlyWait(40,sobesiyahisi,VISIBLE);
        getWebElement(sobesiyahisi).sendKeys("Kardiologiya Poliklinika - Kərimova Nərminə Şövkət");
    }
}
