package Step_Definitions;

import Utilities.AutoHelper;
import io.cucumber.java.en.And;

public class Register_Login_Helper {

        @And("User Register and Login with Autohelper")
           public void userregisterAndloginWithautohelper(){

            AutoHelper.registerLogin();



        }
    }

