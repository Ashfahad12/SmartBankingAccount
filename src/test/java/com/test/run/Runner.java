package com.test.run;

import com.cucumber.Account;

public class Runner extends Account {
	
public static void main(String[] args) {
		
		Account obj = new Account();
		obj.getLogin();
		obj.getAccountInfo();
		obj.getLogout();
		
	}

}
