package seleniumdemo;

//public class demoproject {

	// Import Selenium libraries
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class ChromeBrowserExample {
//	public class demoproject
	{

	    public static void main(String[] args)
	    {

	        // Step 1: Set the path of ChromeDriver
	        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

	        // Step 2: Create WebDriver object for Chrome browser
	        WebDriver driver = new ChromeDriver();

	        // Step 3: Open the website
	        driver.get("https://www.google.com");

	        // Step 4: Print the title of the webpage
	        System.out.println("Page Title: " + driver.getTitle());

	        // Step 5: Close the browser
	        driver.quit();
	    }
	}

