package apr2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Cross_Brw_Testing {
	WebDriver driver;
	@Parameters({"Browser"})
	@BeforeTest
	public void beforeTest(String brw) {
		switch (brw) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case"firefox":
			driver = new FirefoxDriver();
			break;
		default:
			try {
				throw new IllegalArgumentException("Browser value is Not Matching");
			} catch (IllegalArgumentException e) {
				Reporter.log(e.getMessage(),true);
			}
			break;
		}
		
	}

	@Test(dataProvider = "dp")
	public void adminlogin(String user, String pass) throws Throwable {
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/");
		driver.findElement(By.name("txtUsername")).sendKeys(user);
		driver.findElement(By.name("txtPassword")).sendKeys(pass);
		driver.findElement(By.name("Submit")).click();
		Thread.sleep(2000);
		String Expected ="dashboard";
		String Actual = driver.getCurrentUrl();
		if(Actual.contains(Expected))
		{
			Reporter.log("Login success",true);
		}
		else
		{
			//capture error message
			String Err_Message = driver.findElement(By.id("spanMessage")).getText();
			Reporter.log(Err_Message,true);
		}
	}

	@DataProvider
	public Object[][] dp() {
		Object login[][]= {
				{"Admin","Qedge123!@#"},
				{"Ranga","Qedge123!@#"},
				{"Admin","Qedge"},
				{"test","qedge"},
				{"","Qedge123!@#"},
				{"Admin",""},
				{"",""}};
		return login;
		
	}

	@AfterTest
	public void afterTest() {
		driver.quit();
	}

}
