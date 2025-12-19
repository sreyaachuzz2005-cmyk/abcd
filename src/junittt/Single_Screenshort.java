package junittt;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Single_Screenshort {
WebDriver SR;
@Before
public void SS()
{
	SR=new ChromeDriver();
	SR.get("https://www.google.com");
}
@Test
public void SS2() throws IOException {

WebElement Single = SR.findElement(By.xpath("/html/body/div[2]/div[4]/form/div[1]/div[1]/div[1]/div[1]/div[3]/div[2]/div[1]/svg/path"));
File SRC1=Single.getScreenshotAs(OutputType.FILE);
FileHandler.copy(SRC1, new File("./SingleSS//SEll.png"));
}
}
