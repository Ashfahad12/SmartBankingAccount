package com.cucumber.page.factory;

public class PageFactory {
	
	private String appLinq = "file:///C:/Users/tefa2/Downloads/qa_online%20Banking%20monthly_yearly%20statement%20-bug%20fixed.html";
	private String user = "//*[@id='username']";
	private String userValue = "Batch44";
	private String pass = "//*[@id='password']";
	private String passValue = "student123@";
	private String loginBtn = "//*[@value='Login']";
	private String acctBtn = "//*[@id='accountButton']";
	private String logoutBtn = "//*[@id='logoutButton']";
	
	public String getAppLinq() {
		return appLinq;
	}
	public String getUser() {
		return user;
	}
	public String getUserValue() {
		return userValue;
	}
	public String getPass() {
		return pass;
	}
	public String getPassValue() {
		return passValue;
	}
	public String getLoginBtn() {
		return loginBtn;
	}
	public String getAcctBtn() {
		return acctBtn;
	}
	public String getLogoutBtn() {
		return logoutBtn;
	}
	
}
