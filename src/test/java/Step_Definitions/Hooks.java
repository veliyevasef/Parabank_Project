package Step_Definitions;

import Utilities.GWD;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks { // sancaqlama (ardicil davam butun step-ler ucun)

    @After
    public void after(Scenario scenario)
    {
        // eger ssenari irelileyisinde FAIL olar - screenshot lazimdir
        // ve bunu reporta elave etmeliyem

        if (scenario.isFailed()){
            TakesScreenshot ts = (TakesScreenshot) GWD.getDriver();
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            // Extetnt adapter bunu reportda gosterecek
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }

        // test bitende baglanir
       GWD.quitDriver();
    }

    @Before
    public void before(){
        String browser = System.getProperty("browser","chrome");
        GWD.setBrowser(browser);
    }
}
