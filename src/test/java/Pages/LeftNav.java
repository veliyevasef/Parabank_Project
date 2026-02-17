package Pages;

import Utilities.GWD;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeftNav extends ParentalPage {

    public LeftNav() {
        PageFactory.initElements(GWD.getDriver(),this); }

    @FindBy (xpath = "//a[text()='Register']")
    public WebElement RegisterBtn;

    @FindBy (name = "username")
    public WebElement Loginusername;

    @FindBy (name = "password")
    public WebElement Loginpassword;



    @FindBy (xpath = "//a[text()='Log Out']")
    public WebElement Logout;

    @FindBy(xpath = "//a[text()='Request Loan']")
    public WebElement RequestLoan;

    @FindBy (xpath = "//*[@id='loginPanel']/form/div[3]/input[@value='Log In']")
    public WebElement LoginBtn1;


  @FindBy (xpath = "//div[@id='leftPanel']/p")
    public WebElement LoginNameOnPage;







}
