package Step_Definitions;

import Pages.DialogContent;
import Pages.LeftNav;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class Request_Loan {
    LeftNav Ln = new LeftNav();
    DialogContent Dc = new DialogContent();

    @And("Click Request loan button on the Left nav")
    public void clickRequestLoanButtonOnTheleftNav() {


        Ln.myclick(Ln.RequestLoan);
    }


    @And("Type loan ammount")
    public void typeLoanAmmount() {

        Dc.mysendkeys(Dc.Loanamount, "100");

    }

    @And ("Type Down amount")
         public void     typedownAmount(){
        Dc.mysendkeys(Dc.DownPayment,"50");

}
    @Then ("Click Apply now button")
            public void clickapplyNowButton(){
        Dc.myclick(Dc.ApplyBtn);


    }
}
