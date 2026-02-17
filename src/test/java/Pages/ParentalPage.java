package Pages;

import Utilities.GWD;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ParentalPage {

    public WebDriverWait wait=new WebDriverWait(GWD.getDriver(), Duration.ofSeconds(20));
    public static String randomData = RandomStringUtils.randomAlphanumeric(8);
    public void myclick(WebElement element){

        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public void mysendkeys(WebElement element,String input){

        wait.until(ExpectedConditions.visibilityOfAllElements(element));
        element.clear();
        element.sendKeys(input);
    }


    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) GWD.getDriver();
        js.executeScript("arguments[0].scrollIntoView();", element);
    }
    public void assertion(WebElement element,String input){
        wait.until(ExpectedConditions.visibilityOf(element));
        Assert.assertTrue(element.getText().contains(input));



    }

}
