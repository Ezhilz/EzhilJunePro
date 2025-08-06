package org.pojo;

import java.util.List;

import org.base.BaseClassDemo;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOJOClass extends BaseClassDemo {
	public LoginPOJOClass() {
		PageFactory.initElements(driver, this);
	}
	
	//Declare web element
	
	@FindBy(id="email")
	private List<WebElement>txtUser;
	
	@FindBy(id="pass")
	private List<WebElement>txtPass;
	
	@FindBy(xpath="//button[@name='login']")
	private List<WebElement>btn;

	public List<WebElement> getTxtUser() {
		return txtUser;
	}

	public List<WebElement> getTxtPass() {
		return txtPass;
	}

	public List<WebElement> getBtn() {
		return btn;
	}
	
}
