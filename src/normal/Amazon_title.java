package normal;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_title {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver AM;
AM=new ChromeDriver();
AM.get("https://www.amazon.in/");
String Abc=AM.getTitle();
System.out.println("actual title is:"+Abc);

String T = AM.getPageSource();
if (T.contains("Mobiles")) {
	System.out.println("Pass");
}
else
{
	System.out.println("Fail");
}
	}

}
