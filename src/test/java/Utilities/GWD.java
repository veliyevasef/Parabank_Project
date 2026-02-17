package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.Locale;

public class GWD { // GWD - General Web Driver
    private static WebDriver driver;

    // Her thread-in oz driveri olacaq
    private static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();
    // her thread-in oz browser secimi olaca (chrome/firefox/safari)
    private static ThreadLocal<String> threadBrowserName = new ThreadLocal<>();

    public static WebDriver getDriver(){

//        if (driver == null){ // Eger hec driver yaradilmayibsa yenisini yarat
//            driver = new ChromeDriver();
////            driver.manage().window().maximize();
//            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//        }
//
//        // eger evvelden olan bir driver var idise hemin driveri gonder
//        return driver;

        // Dil ferqlilikleri problemini hell etmish oluruq
        Locale.setDefault(new Locale("EN"));
        System.setProperty("user.language","EN");
        // eger brauzer adi daxil edilmeyibse default chrome olsun
        if (threadBrowserName.get() == null){
            threadBrowserName.set("chrome");
        }

        if (threadDriver.get()==null){
            switch (threadBrowserName.get().toLowerCase()){
                case "firefox": threadDriver.set(new FirefoxDriver()); break;
                case "edge": threadDriver.set(new EdgeDriver()); break;
                default:threadDriver.set(new ChromeDriver()); break;
            }
//            threadDriver.get().manage().window().maximize();
            threadDriver.get().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        }

        return threadDriver.get();
    }

    public static void quitDriver(){
        // Test neticelerini gore bilek deye elave etdim
        try {
            Thread.sleep(5000);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }

//        if (driver!=null){
//            // eger driver ishleyirse, baglanmayibsa, quit edib null-a beraber edirem
//            driver.quit();
//            driver=null; // qut etdikden sonra driver-i deaktiv edirem(Cixish)
//        }

        if (threadDriver.get()!=null){
            threadDriver.get().quit();
            threadDriver.remove();
        }
    }

    public static void setBrowser(String browserName){
        threadBrowserName.set(browserName);
    }
}
