package org.pojo;

import java.util.List;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePOJO extends BaseClass {

	public LoginPagePOJO() {
		PageFactory.initElements(driver,this);
	}
	
	//Declare web element as private
	
	@FindBy(id="email")
	private List<WebElement>txtUser; 
	
	@FindBy(id="pass")
	private List<WebElement>txtPass;
	
	@FindBy(xpath="//button[@name='login']")
	private List<WebElement>btnLog;

	public List<WebElement> getTxtUser() {
		return txtUser;
	}

	public List<WebElement> getTxtPass() {
		return txtPass;
	}

	public List<WebElement> getBtnLog() {
		return btnLog;
	}
	
}
