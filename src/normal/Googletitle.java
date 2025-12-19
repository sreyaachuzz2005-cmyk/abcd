package normal;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googletitle {

	public static void main(String[] args) {
		WebDriver dr;
		dr=new ChromeDriver();
		dr.get("https://www.google.com");
	
		String act = dr.getTitle();
		System.out.println("actual title is:"+act);
		String ecx = "google";
		if(act.equalsIgnoreCase(ecx))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}

}
