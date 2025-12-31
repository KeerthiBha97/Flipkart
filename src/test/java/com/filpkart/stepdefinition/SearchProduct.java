package com.filpkart.stepdefinition;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.flipkart.baseclass.BaseClass;
import com.flipkart.objectRepositiory.BuyNow;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SearchProduct {
	
	WebDriver driver;
	BaseClass baseclass = new BaseClass();
	BuyNow buy= new BuyNow();
	
	@Given("user is logged in {string}")
	public void user_is_logged_in(String string) {
		baseclass.openurl(string);
		this.driver = baseclass.driver;
		buy = PageFactory.initElements(driver, BuyNow.class);
	}

	@When("Enter the product in the search box")
	public void enter_the_product_in_the_search_box() {
		baseclass.setTextwithEnter(buy.getSearch(),"Laptop");
		
		
	}

	@And("List all Laptop name")
	public void list_all_laptop_name() {
	    System.out.println(buy.getName().size());


	    for(WebElement product : buy.getName())
	    {
	    	System.out.println(product.getText());
	    }

	    
	    
	}

	@And("List all Laptop price")
	public void list_all_laptop_price() {
	    System.out.println(buy.getPrice().size());
	    
	    for(WebElement amt : buy.getPrice())
	    {
	    	System.out.println(amt.getText());
	    }
	    
	}

	@And("Select Laptop")
	public void select_laptop() {
		 String window = driver.getWindowHandle();
		 baseclass.button(buy.getSamsung());
		 baseclass.switchToChildWindow();

	}

	@And("Click on Addtocart")
	public void click_on_addtocart() {
		By button = By.xpath("//button[text()='Buy Now']");
		
	  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	  for(int i =0;i<2;i++)
	  {
		  try
		  {
			  WebElement button1 = wait.until(ExpectedConditions.elementToBeClickable(button));
			  button1.click();
			  break;
		  }
		  catch (StaleElementReferenceException e) {
	            System.out.println("Retrying due to stale element...");
	        }
	  }
	  
		
		/* By buyNowBtn = By.xpath("//button[text()='Buy Now']");
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    for (int i = 0; i < 2; i++) {
		        try {
		            WebElement button = wait.until(
		                    ExpectedConditions.elementToBeClickable(buyNowBtn)
		            );
		            button.click();
		            break;
		        } catch (StaleElementReferenceException e) {
		            System.out.println("Retrying due to stale element...");
		        }
		    }*/
		
		
	    
	}
	
	
	@Then("Validate the URL")
	public void validate_the_URL() {
		
		
		String url = baseclass.currenturl();
		System.out.println(url);
		
		
	}

}
