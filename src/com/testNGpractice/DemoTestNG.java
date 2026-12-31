package com.testNGpractice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class DemoTestNG {

	@BeforeSuite 
	public void DBconnect() {	
		System.out.println("Connect to the database");
		}
	
	@BeforeClass
	public void LaunchBrowser() {	
		System.out.println("Launch the browser");
		}
	
	@BeforeMethod
	public void Login() {	
		System.out.println("Login the application");
		}
	///
	///
	private void syso() {
		// TODO Auto-generated method stub

	}
	@Test
	
	@AfterClass
	public void Logout() {	
		System.out.println("Logout the app");
		}
	
	@AfterMethod
	public void CloseBrowser() {	
		System.out.println("Close the browser");
		}
	
	@AfterSuite
	public void Closebdb() {	
		System.out.println("Close the DataBase");
		
	}
}
	
	

