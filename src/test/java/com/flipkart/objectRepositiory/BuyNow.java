package com.flipkart.objectRepositiory;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.flipkart.baseclass.BaseClass;


public class BuyNow {
	
	
	public void BuyNow()
	{
		PageFactory.initElements(BaseClass.driver, this);
		
	}
	
	
	@FindBy(xpath="//input[@class='lNPl8b']")
	private WebElement search;
	
	@FindBy(xpath = "//div[@class='RG5Slk']")
	private  List<WebElement> name;
	
	@FindBy(xpath = "//div[@class='hZ3P6w DeU9vF']")
	private List<WebElement> price;
	
	@FindBy(xpath ="(//div[@class='RG5Slk'])[1]")
	private WebElement samsung;
	
	@FindBy(xpath ="//button[text()='Buy Now']")
	private WebElement button;
	

	public WebElement getSearch() {
		return search;
	}

	public List<WebElement> getName() {
		return name;
	}

	public List<WebElement> getPrice() {
		return price;
	}

	public WebElement getSamsung() {
		return samsung;
	}

	public WebElement getBuyNowBtn() {
		return button;
	}

	
	
	

}
