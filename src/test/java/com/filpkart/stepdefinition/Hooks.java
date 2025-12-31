package com.filpkart.stepdefinition;

import com.flipkart.baseclass.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	BaseClass base = new BaseClass();
	
	
	@Before
	public void browser_start()

	{
		base.launch();
		System.out.println("HOOKS EXECUTED");
	}
	
	
	@After
	public void browser_end()
	{
		
		base.quit();
		System.out.println("HOOKS Ended");
	}

}
