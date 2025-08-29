package com.stepdefinition;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojo.LoginPagePOJO;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class StepDefinition extends BaseClass{
	LoginPagePOJO  l;
	@Given("User is on login page")
	public void user_is_on_login_page() {
	   
	}
	
	@When("User enters the username,password and click login button")
	public void user_enters_the_username_password_and_click_login_button() {
		l=new LoginPagePOJO();
		types(l.getTxtUser().get(0),"Arunkumar");
		types(l.getTxtPass().get(0),"Arun@123");
		btnLogin(l.getBtnLog().get(0));;
		
	   
	}
	@Then("User get success message")
	public void user_get_success_message() {
	   System.out.println("Done....");
	}
}
