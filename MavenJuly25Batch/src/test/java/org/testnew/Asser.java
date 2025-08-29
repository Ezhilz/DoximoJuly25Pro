package org.testnew;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Asser {	

	@Test(groups="smoke")
	private void tc1() {
		Assert.assertTrue(false);
		System.out.println("Test case 1");
		}
	
	@Test(dependsOnGroups= "smoke",alwaysRun=true)
	private void tc2() {
		System.out.println("Test case 2");
		
		
		}
	@Test(groups="smoke")
	private void tc3() {
		System.out.println("Test case 3");
		}
	
	
}
