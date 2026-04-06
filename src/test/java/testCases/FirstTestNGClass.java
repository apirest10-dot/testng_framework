package testCases;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import config.AppUtil1;

public class FirstTestNGClass extends AppUtil1 {
@Test
public void admin() {
	driver.findElement(By.xpath("//b[normalize-space()='Admin']")).click();
	Reporter.log("Executing admin Test",true);
}
@Test
public void pim() {
	driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
	Reporter.log("Executing pim Test",true);
}
@Test
public void leave() {
	driver.findElement(By.xpath("//b[normalize-space()='Leave']")).click();
	Reporter.log("Executing leave Test",true);
}
}
