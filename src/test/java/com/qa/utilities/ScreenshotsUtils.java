package com.qa.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotsUtils {

	public static String takeScreenshot(WebDriver driver,String testName )
	{
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotDir = "D:/sumanth jv/Project/screenshots/";
        String screenshotPath = screenshotDir + testName + "_" + timeStamp + ".png";       
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(screenshotPath);
        try {
            FileHandler.copy(srcFile, destFile);
            System.out.println(" Screenshot saved at: " + screenshotPath);
        } catch (IOException e) {
            System.out.println(" Screenshot saving failed: " + e.getMessage());
        }
        return screenshotPath;
	}
}
