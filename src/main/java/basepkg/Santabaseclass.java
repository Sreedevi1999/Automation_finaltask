package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class Santabaseclass {
	
public WebDriver driver	;
public String url="https://santamonicaedu.in/";

@BeforeMethod

public void start()
{
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get(url);
}



/*public void findCourse() throws IOException
{
	String originalWindow = driver.getWindowHandle();
	
	course.click();
	
	for (String handle : driver.getWindowHandles()) 
		
		if (!handle.equals(originalWindow)) 
		{	
	        driver.switchTo().window(handle);
	        break;
		}*/
	
	//File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	//FileHandler.copy(src, new File("C:\\Users\\sreed\\OneDrive\\Desktop\\SELENIUM ATOMATION\\santa.png"));
	
	
	/*String c = driver.getPageSource();
	if(c.contains("Search Program"))
	{
		System.out.println("Text is present");
	}
	else
	{
		System.out.println("Text is not present");
	}
	
	driver.close();

	*/
//
//}

/*	public void hover()
{
	Actions act = new Actions(driver);
	act.moveToElement(study).perform();
	germany.click();
}

public void logo()
{
	santalogo.click();
	
	boolean lo = santalogo.isDisplayed();
	
	if(lo)
	{
		System.out.println("logo is displayed");
	}
	else
	{
		System.out.println("logo not dispalyed");
	}
}

public void scroll()
{
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
}

public void enquiryButton()
{
	boolean enqButton = enquiry.isDisplayed();
	
	if(enqButton)
	{
		System.out.println("Button is present");
	}
	else
	{
		System.out.println("Button is not present");
	}
}
public void contactUs()
{
	contact.click();
	
	Actions act = new Actions(driver);
	act.moveToElement(contact).perform();
	office.click();
	
	name.sendKeys("Abc");
	email.sendKeys("abc@yopmail.com");
	phno.sendKeys("1234567890");
	subject.sendKeys("Enquiry");
	message.sendKeys("Hi");
	
	
}

}	
*/

}
