package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.BaseClass;

public class LoginPage extends BaseClass {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[@class=\"ico-login\"]")
	WebElement loginButton;

	@FindBy(xpath = "//*[@id=\"Email\"]")
	WebElement loginemail;

	@FindBy(xpath = "//*[@id=\"Password\"]")
	WebElement loginpassword;

	@FindBy(xpath = "//*[@id=\"RememberMe\"]")
	WebElement checkBox;

	@FindBy(xpath = "//*[@class=\"button-1 login-button\"]")
	WebElement loginbtnsubmit;
	
	@FindBy(xpath = "(//a[@class='account'])[1]")
    WebElement account; 

	public void loginCred(String email, String pass) {
		loginButton.click();
		loginemail.sendKeys(email);
		loginpassword.sendKeys(pass);
		checkBox.click();

	}

	public void login() {
		loginbtnsubmit.click();
	}
	
	public String accountverify()
	{
		String acc=account.getText();
		return acc;
	}
}
