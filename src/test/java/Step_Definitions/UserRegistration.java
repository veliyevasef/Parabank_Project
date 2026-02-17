package Step_Definitions;

import Pages.DialogContent;
import Pages.LeftNav;
import Utilities.GWD;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Random;

public class UserRegistration {

    DialogContent Dc=new DialogContent();
    LeftNav Ln=new LeftNav();

    public static String randomData = RandomStringUtils.randomAlphanumeric(8);
    public static String randomNum = RandomStringUtils.randomNumeric(5);
    public static String randomPNum = RandomStringUtils.randomNumeric(9);
    @Given("Navigate To Parabank")
    public void navigateToParabank() {
        GWD.getDriver().get("https://parabank.parasoft.com/parabank/index.htm");


    }

    @And("click Registration button")
    public void clickRegistrationButton() {
        Ln.myclick(Ln.RegisterBtn);

    }
    @And("Fill required blanks")
    public void fillRequiredBlanks() {
        randomData= RandomStringUtils.randomAlphanumeric(8);
        randomNum = RandomStringUtils.randomNumeric(5);
        randomPNum = RandomStringUtils.randomNumeric(9);


        Dc.mysendkeys(Dc.cstmrfrstname,randomData);
        Dc.mysendkeys(Dc.cstmrLastname,randomData);
        Dc.mysendkeys(Dc.adress,randomData);
        Dc.mysendkeys(Dc.adressCity,randomData);
        Dc.mysendkeys(Dc.adressState,randomData);
        Dc.mysendkeys(Dc.zipCode,"AZ1111");
        Dc.mysendkeys(Dc.phoneNumber,randomPNum);
        Dc.mysendkeys(Dc.cstmrSSN,randomNum);
        Dc.mysendkeys(Dc.cstmrUsername,randomData);
        Dc.mysendkeys(Dc.cstmrPassword,randomData);
        Dc.mysendkeys(Dc.confirmPassword,randomData);

        System.out.println("Username: "+ randomData+
                "\n"+"Password: "+randomData);

    }

    @When("Click Register button on the Dialog content")
    public void clickRegisterButtonOnTheDialogContent() {
        Dc.myclick(Dc.registerBtn);
    }

    @Then("User should be registered successfully")
    public void userShouldBeRegisteredSuccessfully() {
        // Write code here that turns the phrase above into concrete actions

    }

    @And("Logout")
    public void logout() {
        Ln.myclick(Ln.Logout);

    }




}
