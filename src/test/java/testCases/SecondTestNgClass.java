package testCases;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import config.Apputil2;

public class SecondTestNgClass extends Apputil2 {
	@Test(priority = 2)
	public void addition()
	{
		driver.findElement(By.name("display")).sendKeys("34567");
		driver.findElement(By.xpath("(//input[@id='btn'])[6]")).click();
		driver.findElement(By.name("display")).sendKeys("567");
		driver.findElement(By.xpath("(//input[@id='btn'])[20]")).click();
		String addres =  driver.findElement(By.name("display")).getAttribute("value");
		Reporter.log(addres+"    "+"Executing Addtion test",true);
		
	}
	@Test(priority = 0,enabled = false)
	public void multiplication()
	{
		driver.findElement(By.name("display")).sendKeys("6767");
		driver.findElement(By.xpath("(//input[@id='btn'])[16]")).click();
		driver.findElement(By.name("display")).sendKeys("67");
		driver.findElement(By.xpath("(//input[@id='btn'])[20]")).click();
		String mulres =  driver.findElement(By.name("display")).getAttribute("value");
		Reporter.log(mulres+"    "+"Executing multiplication test",true);
		
	}
	@Test(priority = 1)
	public void division()
	{
		driver.findElement(By.name("display")).sendKeys("756756");
		driver.findElement(By.xpath("(//input[@id='btn'])[16]")).click();
		driver.findElement(By.name("display")).sendKeys("21");
		driver.findElement(By.xpath("(//input[@id='btn'])[20]")).click();
		String divres =  driver.findElement(By.name("display")).getAttribute("value");
		Reporter.log(divres+"    "+"Executing division test",true);
		
	}


}
