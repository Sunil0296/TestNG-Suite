package dataProviders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders {

	WebDriver driver;
	
	
	@BeforeClass
	void setUp() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	
	@Test(dataProvider = "dp")
	void testLogin(String email , String password) {
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		

	}
	
	
	@Test
	void tearDown() {
		//driver.quit();
	}
	
	
	@DataProvider(name="dp")
	Object[][] loginData() {
		Object  data[][] = {
				{"abc@gmail.com","rmzw5253"},
				{"pqr@gmail.com","rmzw5254"},
				{"xyz@gmail.com", "rmzw5252"}			
		};
		return data;
	}
}
