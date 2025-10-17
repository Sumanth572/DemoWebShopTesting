package com.qa.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.base.BaseClass;
import com.qa.utilities.ScreenshotsUtils;

public class TestListeners extends BaseClass implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println(" Test Failed: " + result.getName());
        ScreenshotsUtils.takeScreenshot(driver, result.getName());
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }
    @Override
    public void onStart(ITestContext context) {
        System.out.println(" Starting Test Suite: " + context.getName());
    }
    @Override
    public void onFinish(ITestContext context) {
        System.out.println(" Finished Test Suite: " + context.getName());
    }
}
