package FactoryUtility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	WebDriver driver;
	
	public void captureScreenshot(String testname) throws IOException {
		TakesScreenshot tc=(TakesScreenshot)driver;
		File src= tc.getScreenshotAs(OutputType.FILE);
		File target= new File("file path"+testname+".png");
		FileUtils.copyFile(src, target);
		
	}
	

}
