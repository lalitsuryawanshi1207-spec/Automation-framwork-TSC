package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;

public class Tc01Test extends BaseTest{
	
	@Test
	public void loginTest() {
		
		LoginPage log= new LoginPage(driver);
		log.getTitle();
	}

}
