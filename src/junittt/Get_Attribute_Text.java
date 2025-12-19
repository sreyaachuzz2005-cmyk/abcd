package junittt;

import org.jspecify.annotations.Nullable;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Attribute_Text {
WebDriver BC;
@Before
public void atritex()
{
	BC=new ChromeDriver();
	BC.get("https://register.rediff.com/register/register.php?FormName=user_details");
	
}
@Test
public void TexAtri()
{
	WebElement DS = BC.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/label"));
	String HS = DS.getText();
	System.out.println(HS);
	
	
	
	
	 WebElement ab = BC.findElement(By.xpath("//*[@id=\"Register\"]"));
	 @Nullable
	String Actual = ab.getAttribute("value");
		System.out.println(Actual);
	 String expected="Create Attribute";
	

}

}
