package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import FactoryUtility.APIClient;
import Pages.LoginPage;
import io.restassured.response.Response;

public class Tc01Test extends BaseTest{
	
	@Test
	public void loginTest() {
		
		LoginPage log= new LoginPage(driver);
		log.getTitle();
		
		String sessionId=driver.manage().getCookieNamed("JSESSIONID").getValue();
		Response rs= APIClient.getMethod("/products", sessionId);
		
		Assert.assertEquals(rs.getStatusCode(), 200);
		
	}

}
