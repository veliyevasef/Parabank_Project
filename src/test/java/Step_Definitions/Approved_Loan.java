package Step_Definitions;

import Pages.DialogContent;
import Pages.ParentalPage;
import io.cucumber.java.en.And;

public class Approved_Loan {

    DialogContent Dc=new DialogContent();
    ParentalPage prntl=new ParentalPage();
    @And  ("User loan should be approved")
    public void  userLoanShouldBeApproved(){
        prntl.assertion(Dc.LoanAprMsg,"approved");
        System.out.println("Approved loan msg : "+ Dc.LoanAprMsg.getText());



    }
}
