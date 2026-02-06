package dataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class testDemo_DDT {
	public WebDriver  driver;
	@Test(dataProvider="EasyCalculation")
	
	public void Browser(String Username, String Password) {
		driver =  Helper.startBrowser("Chrome");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturedScreenShot(driver, "1.LogIn to easy calculation application");
		driver.findElement(By.id("log_email")).sendKeys(Username);
		driver.findElement(By.id("log_password")).sendKeys(Password);
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedScreenShot(driver, "2.LogOut to easy calculation application");
	}
	@DataProvider (name="EasyCalculation")
	public Object[][] passData() {
		Object[][] data = new Object [3][2];
		data[0][0] = "98989898989";
		data[0][1]= "passs";
		
		data[1][0] = "80009898989";
		data[1][1]= "password";
		
		data[2][0] = "7111118989";
		data[2][1]= "Password";
		
		return data;
		
	}
	
	@AfterTest
	public void exit() {
		driver.quit();
	}
}
