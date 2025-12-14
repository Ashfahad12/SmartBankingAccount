package com.cucumber;

import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.cucumber.page.factory.PageFactory;

public class Account implements SmartBankingAccount {
	
	WebDriver driver;
	PageFactory pf;
	
	@Override
	public void getLogin() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		pf = new PageFactory();
		driver.navigate().to(pf.getAppLinq());
		driver.findElement(By.xpath(pf.getUser())).sendKeys(pf.getUserValue());
		driver.findElement(By.xpath(pf.getPass())).sendKeys(pf.getPassValue());
		driver.findElement(By.xpath(pf.getLoginBtn())).click();
		
	}
	
	@Override
	public void getAccountInfo() {
		
		driver.findElement(By.xpath(pf.getAcctBtn())).click();
		
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
		System.out.println("Row count = " +rows.size()); 
		
		List<WebElement> columns = driver.findElements(By.xpath("//table/tbody/tr/td"));
		System.out.println("Column count = " +columns.size()); 
		
		for(int i=0; i <columns.size(); i++) {
			System.out.println(columns.get(i).getText());
			
		}
		
	}
	
	@Override
	public void getLogout() {
		
		driver.findElement(By.xpath(pf.getLogoutBtn())).click();
		
		driver.quit();
		
	}

}
