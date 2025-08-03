package Testing;

import java.awt.Dimension;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebAutomation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in");
		
		// Please maximize the login page, with thread time.
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		// There is navigate back method for one step back.
//		Thread.sleep(3000);
//		driver.navigate().back();
		
		
		// there is navigate method use with forward for one step go ahead.
//		Thread.sleep(2000);
//		driver.navigate().forward();
		
		
		// There is refresh method use for the refresh the login page.
//		Thread.sleep(2000);
//		driver.navigate().refresh();
		
		
		// There is window minimize method for the minimize the open app or web.
//		Thread.sleep(2000);
//		driver.manage().window().minimize();
		

		// for finding the URL of the page we use below given method.
//		String url= driver.getCurrentUrl();
//		System.out.println(url);


		// for finding the title of the page we use below given method that is title.
//		String title=driver.getTitle();
//		System.out.println(title);
//		
		

		
		// Here start from WebElement process.
		
		// We fill username in the page through Xpath.
//		WebElement Username = driver.findElement(By.xpath("//input[@name='username']"));
//		Username.sendKeys("College");
//		
//		// We fill password section using through Xpath.
//		
//		WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
//		password.sendKeys("Mili@123");
//		
//		
//		// we Mark Box that is given Remember me mean CheckBox.
//		WebElement checkbox=driver.findElement(By.xpath("//input[@name='rememberUn']"));
//		checkbox.click();
//		
//		
//		// if we work with Links then we use below command.
//		Thread.sleep(5000);
//		WebElement forgate_password=driver.findElement(By.linkText("Forgot Your Password?"));
//		forgate_password.click();
		
		
		// Here i am using webelement for search in search baar on amazon.in site par
		
		WebElement searchbox=driver.findElement(By.xpath("//input[@name='field-keywords']"));
		searchbox.sendKeys("headphone");
//		
		Thread.sleep(2000);
		WebElement searchclick=driver.findElement(By.xpath("//input[@type='submit']"));
		searchclick.click();
		
		
		// If we want check menu of the account do it.
//		Thread.sleep(3000);
//		WebElement menu=driver.findElement(By.xpath("//button[@aria-label='Expand Account and Lists']"));
//		menu.click();
//		
		
// 		 We want to check order do it.
//		Thread.sleep(3000);
//		WebElement ordercheck=driver.findElement(By.xpath("//a[@id='nav-orders']"));
//		ordercheck.click();		
		
		
		// Open the item that you choose using link.
		Thread.sleep(3000);
		WebElement bastu=driver.findElement(By.linkText("Boult Newly Launched Fluid X Headphones Bluetooth Wireless with 60H Playtime, 40mm Bass Driver, Zen ENC Mic, Type-C Charging, Combat™Gaming Mode, BTv 5.4, Headphones Wireless with mic (Ivory White)"));
		bastu.click();
//		
//		
//		
//		String title=driver.getTitle();
//		System.out.println(title);
//		

		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)");
		
		Thread.sleep(3000);
//		// Increase or decrease item using dropdown.
//		WebElement dropdown=driver.findElement(By.xpath("//span[@data-action='a-dropdown-button']"));
//		WebElement productQuantity = driver.findElement(By.xpath("//a[@id='quantity_4']"));
//
//		
//		
//		Actions action = new Actions(driver);
//		action.moveToElement(dropdown).click().build().perform();
//		
//		action.moveToElement(productQuantity).click().build().perform();
////		
////		
//		Thread.sleep(3000);
////		// Add to Cart Item.
//		WebElement cart=driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
//		cart.click();
////		
//		
//		
//		
//		
//		
//		
//		
//		// close the page.
////		driver.close();
//		

		WebElement dropdown = driver.findElement(By.xpath("//span[@data-action='a-dropdown-button']"));
		js.executeScript("arguments[0].click();", dropdown);

		// Wait for dropdown options to appear
		Thread.sleep(1000); // You can replace with WebDriverWait if needed

		// Click on quantity 3 option using JavaScript
		WebElement quantityOption = driver.findElement(By.xpath("//a[@id='quantity_3']"));
		js.executeScript("arguments[0].click();", quantityOption);

	}

}
