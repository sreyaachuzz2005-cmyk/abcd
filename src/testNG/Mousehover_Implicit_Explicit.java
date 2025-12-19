package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mousehover_Implicit_Explicit {
WebDriver sv;
@BeforeTest
public void imp_Meth()
{
	sv=new ChromeDriver();
}
@BeforeMethod
public void imp_Tes()
{
	sv.get("https://www.ebay.com/");
}
@Test
public void mhtest()
{
	//sv.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	
	WebElement G = sv.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[5]/a"));
	
	
	Actions act=new Actions(sv);
	act.moveToElement(G);
	act.perform();
	//sv.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[5]/div[2]/div[1]/nav[1]/ul/li[1]/a")).click();
	
	WebDriverWait wait=new WebDriverWait(sv,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[5]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
}
}
