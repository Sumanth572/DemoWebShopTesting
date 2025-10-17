package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseClass;
import com.qa.pages.RegistrationPage;

public class TC_RegisterPage_002 extends BaseClass {

	@Test(priority=1)
	public void test() {
		TC_linkTest_001 tc1 = new TC_linkTest_001();
		tc1.linkTest();
	}

	@Test(priority=2)
	public void test2() {
		RegistrationPage rp = new RegistrationPage(driver);
		rp.registerUser("Sumanth","Kadiyam","ksumanth@gmail.com");
	    rp.userPassword("Sumanth2", "Sumanth2");
	    rp.register();
	
	
	}
	
	@Test(priority=3)
	public void TestUserVerify()
	{
		RegistrationPage rp = new RegistrationPage(driver);
		String actualUser=rp.user();
		System.out.println("Actual User :"+actualUser);
		String exceptUser="ksumanth@gmail.com";
		System.out.println("Except User :"+exceptUser);

		Assert.assertEquals(actualUser, exceptUser);
	}

}
