import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumPro {

	public static void main(String[] args) {
		
  		
       System.setProperty("webdriver.chrome.driver", "E:\\A Testing Software\\Chromedriver103\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		System.out.println("PostJira2");
		System.out.println("PostJira3");

	}

}
