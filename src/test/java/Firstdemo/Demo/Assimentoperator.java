package Firstdemo.Demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
class Assimentoperator {
//
    public static void main(String[] args) {
//
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(i);
//        }
//    }
//}
    	
	 {
	        // TODO Auto-generated method stub
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.amazon.in/?&tag=googinhydr1-21&ref=pd_sl_7inbnk8cwx_b&adgrpid=58372210709&hvpone=&hvptwo=&hvadid=617656877679&hvpos=&hvnetw=g&hvrand=8889907119346248140&hvqmt=b&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9197791&hvtargid=kwd-298741531894&hydadcr=15411_2322987&mcid=da102a640eac397aa00c142268fb0aed&hvocijid=8889907119346248140--&hvexpln=0&gad_source=1");
	        driver.manage().window().maximize();
	        driver.navigate().to("https://www.facebook.com/"); 
	        WebElement email = driver.findElement(By.name("email"));
	        email.sendKeys("joshisujay@gmail.com");
	        WebElement login = driver.findElement(By.linkText("Log in"));
	        login.click();
	    }
    }
	}









