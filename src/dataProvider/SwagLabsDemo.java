//1. Parameterize(DDT) the test using TestNG dataProvider 
//2. User should use firefox browser
//3. Use different data parameterize
//   Pass String Values for UserName and PassWord
//4. Take ScreenShot for login and logout
//5. Use DataProvider to pass different values using "https://www.saucedemo.com/"
//6. Push the code to git
package dataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class SwagLabsDemo {

	public WebDriver  driver;
	@Test(dataProvider="SwagLabs")
	
	public void Browser(String Username, String Password) {
		driver =  Helper.startBrowser("Firefox");
		driver.get("https://www.saucedemo.com/");
		
		Reusability.capturedScreenShot(driver, "1.LogIn to Swag Labs application");
		
		driver.findElement(By.id("user-name")).sendKeys(Username);
		driver.findElement(By.id("password")).sendKeys(Password);
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		Reusability.capturedScreenShot(driver, "2.LogOut to Swag Labs application");
	}
	@DataProvider (name="SwagLabs")
	public Object[][] passData() {
		Object[][] data = new Object [3][2];
		data[0][0] = "standard_user";
		data[0][1]= "secret_sauce";
		
		data[1][0] = "locked_out_user";
		data[1][1]= "secret_sauce";
		
		data[2][0] = "problem_user";
		data[2][1]= "secret_sauce";
		
		return data;
		
	}
	
	@AfterTest
	public void exit() {
		driver.quit();
	}
}
