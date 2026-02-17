package Pages;

import Utilities.GWD;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DialogContent extends ParentalPage {
    public DialogContent() {
        PageFactory.initElements(GWD.getDriver(), this);
    }


    @FindBy(id = "customer.firstName")
    public WebElement cstmrfrstname;

    @FindBy(id = "customer.lastName")
    public WebElement cstmrLastname;

    @FindBy(id = "customer.address.street")
    public WebElement adress;

    @FindBy(id = "customer.address.city")
    public WebElement adressCity;

    @FindBy(id = "customer.address.state")
    public WebElement adressState;

    @FindBy(id = "customer.address.zipCode")
    public WebElement zipCode;

    @FindBy(id = "customer.phoneNumber")
    public WebElement phoneNumber;

    @FindBy(id = "customer.ssn")
    public WebElement cstmrSSN;

    @FindBy(id = "customer.username")
    public WebElement cstmrUsername;

    @FindBy(id = "customer.password")
    public WebElement cstmrPassword;

    @FindBy(id = "repeatedPassword")
    public WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    public WebElement registerBtn;

    @FindBy(xpath = "//input[@id='amount']")
    public WebElement Loanamount;

    @FindBy(xpath = "//input[@id='downPayment']")
    public WebElement DownPayment;

    @FindBy(xpath = "//input[@value='Apply Now']")
    public WebElement ApplyBtn;

    @FindBy(xpath = "//div[@id='loanRequestApproved']/p")
    public WebElement LoanAprMsg;

    }
