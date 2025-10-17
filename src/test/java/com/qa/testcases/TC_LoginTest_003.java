package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseClass;
import com.qa.pages.LoginPage;

public class TC_LoginTest_003 extends BaseClass {
	
	public LoginPage lp;
	@Test(priority=1)
	public void test1()
	{
		TC_linkTest_001 tc1 = new TC_linkTest_001();
		tc1.linkTest();
	}
	@Test(priority=2)
	public void test2()
	{
		lp=new LoginPage(driver);
		lp.loginCred("ksumanth@gmail.com", "Sumanth2");
	    lp.login();
	
	}
	@Test(priority=3)
	public void test3()
	{
		lp=new LoginPage(driver);
		String actualUser=lp.accountverify();
		System.out.println("actual user "+actualUser);
		String exceptUser="ksumanth@gmail.com";
		System.out.println("except User :"+exceptUser);
		Assert.assertEquals(actualUser, exceptUser);
	}
}
