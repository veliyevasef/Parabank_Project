package Step_Definitions;

import Pages.DialogContent;
import Pages.LeftNav;
import Pages.ParentalPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Log_in {
    DialogContent Dc=new DialogContent();
    LeftNav Ln=new LeftNav();
    UserRegistration data=new UserRegistration();
    ParentalPage prntl=new ParentalPage();

    @And("Fill username and password")
    public void fillUsernameAndPassword() {
       String loginData=data.randomData;
        Ln.mysendkeys(Ln.Loginusername,loginData);
        Ln.mysendkeys(Ln.Loginpassword, loginData);

        System.out.println("Login Data: "+loginData);

    }

    @When("click Log in button")
    public void clickLogInButton() {
      Ln.myclick(Ln.LoginBtn1);

        System.out.println("Klik etdi");

    }



    @Then("User should be log in successfully")
    public void userShouldBeLogInSuccessfully() {
        System.out.println(Ln.LoginNameOnPage.getText());
        prntl.assertion(Ln.LoginNameOnPage,"Welcome");



    }
}
