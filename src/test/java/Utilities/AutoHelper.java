package Utilities;

import Pages.DialogContent;
import Pages.LeftNav;
import Pages.ParentalPage;
import Step_Definitions.UserRegistration;
import org.apache.commons.lang3.RandomStringUtils;

public class AutoHelper{
    public static String randomData;
    public static String randomNum;
    public static String randomPNum;

public static String registerLogin() {


    DialogContent Dc = new DialogContent();
    LeftNav Ln = new LeftNav();
    UserRegistration data = new UserRegistration();
    ParentalPage prntl = new ParentalPage();

    Ln.myclick(Ln.RegisterBtn);
    randomData = RandomStringUtils.randomAlphanumeric(8);
    randomNum = RandomStringUtils.randomNumeric(5);
    randomPNum = RandomStringUtils.randomNumeric(9);


    Dc.mysendkeys(Dc.cstmrfrstname, randomData);
    Dc.mysendkeys(Dc.cstmrLastname, randomData);
    Dc.mysendkeys(Dc.adress, randomData);
    Dc.mysendkeys(Dc.adressCity, randomData);
    Dc.mysendkeys(Dc.adressState, randomData);
    Dc.mysendkeys(Dc.zipCode, "AZ1111");
    Dc.mysendkeys(Dc.phoneNumber, randomPNum);
    Dc.mysendkeys(Dc.cstmrSSN, randomNum);
    Dc.mysendkeys(Dc.cstmrUsername, randomData);
    Dc.mysendkeys(Dc.cstmrPassword, randomData);
    Dc.mysendkeys(Dc.confirmPassword, randomData);
    Dc.myclick(Dc.registerBtn);
    Ln.myclick(Ln.Logout);

  //  String loginData = data.randomData;
    Ln.mysendkeys(Ln.Loginusername, randomData);
    Ln.mysendkeys(Ln.Loginpassword, randomData);

    System.out.println("Login Data: " + randomData);

    Ln.myclick(Ln.LoginBtn1);
    System.out.println(Ln.LoginNameOnPage.getText());
    prntl.assertion(Ln.LoginNameOnPage,"Welcome");

    return randomData;
}

}
