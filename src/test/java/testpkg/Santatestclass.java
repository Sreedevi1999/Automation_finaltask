package testpkg;

import org.testng.annotations.Test;

import basepkg.Santabaseclass;
import pagepkg.Santapageclass;

public class Santatestclass  extends Santabaseclass{
	
	@Test
	
	public void test() throws Exception
	{
		Santapageclass ob = new Santapageclass(driver);
		ob.title();	
		ob.findcourse();
		ob.hover();
	    ob.logo();
		ob.scroll();
		ob.enquiryButton();
		ob.contactUs();
	}


}
