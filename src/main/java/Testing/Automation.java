package Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
//driver.get("https://www.linkedin.com");

// we have one more method for geting the URL of the link. and that is navigate.

driver.navigate().to("https://www.amazon.in");
//driver.manage().window().maximize();
//
//// There is sleep time use for wainting for a second. and findelement by id, xpath se.
//Thread.sleep(2000);
//driver.findElement(By.xpath("//a[@id='nav-orders']")).click();

// There is navigate back method for one step back.
//Thread.sleep(2000);
//driver.navigate().back();
//
//
//// there is navigate method use with forward for one step go ahead.
//Thread.sleep(2000);
//driver.navigate().forward();
//
//
//// There is refresh method use for the refresh the login page.
//Thread.sleep(2000);
//driver.navigate().refresh();
//
//
//// There is window minimize method for the minimize the open app or web.
//Thread.sleep(2000);
//driver.manage().window().minimize();


// for finding the URL of the page we use below given method.

//String url= driver.getCurrentUrl();
//System.out.println(url);


// for finding the title of the page we use below given method that is title.
//String title=driver.getTitle();
//System.out.println(title);


//Dimension d=new Dimension(500, 300);
//driver.manage().window().setSize(d);
//
//Thread.sleep(2000);
//
//Point p=new Point(300, 200);
//driver.manage().window().setPosition(p);


//driver.quit();  // ye turant Red Cross kar deta hai.
//driver.close(); // 



	}

}
