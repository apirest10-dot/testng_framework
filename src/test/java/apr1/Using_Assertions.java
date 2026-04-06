package apr1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Using_Assertions {
WebDriver driver;
@BeforeMethod
public void setUp()
{
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://google.com");
}
@Test
public void testCase1()
{
	String Expected ="Google";
	String Actual = driver.getTitle();
	try {
		Assert.assertEquals(Actual, Expected, "Title is Not matching");
	} catch (AssertionError e) {
		System.out.println(e.getMessage());
	}
	
}
@Test
public void testCase2()
{
	String Expected ="Gmail";
	String Actual = driver.getTitle();
	try {
		Assert.assertEquals(Actual, Expected, "Title is Not matching");
	} catch (AssertionError e) {
		System.out.println(e.getMessage());
	}
	
}
@AfterMethod
public void tearDown()
{
	driver.quit();
}
}
