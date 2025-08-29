package org.doximo;

import org.openqa.selenium.WebElement;

public class SampleProgram  extends BaseClassDemo{

	public static void main(String[] args) {
		launchBrowser();
		maximizeWindow();
		loadUrl("https://www.facebook.com/");
		LoginPagePOJOClass l=new LoginPagePOJOClass();
		
		types(l.getTxtUser().get(0),"Arun");
		types(l.getTxtPass().get(0),"Arun@123");
		
		btnLogin(l.getBtnLog().get(0));
		quitBrowser();
	}

}
