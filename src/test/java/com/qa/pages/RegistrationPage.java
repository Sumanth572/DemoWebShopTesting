package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.BaseClass;

public class RegistrationPage extends BaseClass{
	
     public RegistrationPage(WebDriver driver)
     {
    	 PageFactory.initElements(driver,this);
     }
     
    
     
     @FindBy(xpath="//a[@class=\"ico-register\"]")
     WebElement registerButton;
     
     @FindBy(xpath="//*[@id='gender-male']")
     WebElement genderButton;
     
     @FindBy(xpath="//input[@id=\"FirstName\"]")
     WebElement firstName;
   
     @FindBy(xpath="//input[@id=\"LastName\"]")
     WebElement lastName;
     
     @FindBy(xpath="//input[@id=\"Email\"]")
     WebElement email;
     
     @FindBy(xpath="//input[@id=\"Password\"]")
     WebElement password;
     
     @FindBy(xpath="//input[@id=\"ConfirmPassword\"]")
     WebElement confirmpassword;
	
     @FindBy(xpath="//*[@id=\"register-button\"]")
     WebElement confirmregister;
     
     @FindBy(xpath="(//a[@class='account'])[1]")
     WebElement account;
     
	
     public void registerUser(String first,String last,String mail)
	{
		registerButton.click();
		genderButton.click();
		firstName.sendKeys(first);
		lastName.sendKeys(last);
	    email.sendKeys(mail);
		
	}
     public void userPassword(String pass,String confirmPass)
     {
    	 password.sendKeys(pass);
    	 confirmpassword.sendKeys(confirmPass);
     }
     
     public void register()
     {
    	 confirmregister.click();
     }
     
     public String user()
     {
    	 String acc=account.getText();
    	 return  acc;
     }

}
