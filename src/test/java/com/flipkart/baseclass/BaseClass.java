package com.flipkart.baseclass;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	public static WebDriver driver;
	protected static Actions actions;
	protected static JavascriptExecutor js;

	
	public void launch()
	{
		try
		{
			
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		actions= new Actions(driver);
		js = (JavascriptExecutor) driver;
		driver.manage().window().maximize();
		
		}
		catch(Exception e)
		{			
			 e.printStackTrace();
		}
	}
	
	public void openurl(String url)
	{
		try
		{
		
		driver.get(url);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}

	}
	
	public void title()
	{
		try
		{
		driver.getTitle();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public String currenturl()
	{
		try
		{
		driver.getCurrentUrl();
		return toString();
		}
		catch(Exception e)
		
		{
			e.printStackTrace();
			return null;
		}
		
	}
	
	public void pagesource()
	{
		try
		{
		driver.getPageSource();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void close()
	{
		try
		{
		driver.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void quit()
	{
		try
		{
		driver.quit();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void navigateurl(String url)
	{
		try
		{
		driver.navigate().to(url);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void navigateback() 
	{
		try
		{
		driver.navigate().back();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void navigateforward()
	{
		try
		{
		driver.navigate().forward();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void navigaterefresh()
	{
		try
		{
		driver.navigate().refresh();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void max()
	{
		try
		{
		driver.manage().window().maximize();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void min()
	{
		try
		{
		driver.manage().window().minimize();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	 public static WebElement elementToBeClickable(String element, long seconds) {
		 try
		 {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(element)));
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
			 return null;
		 }
		 

	    }
		
	 public static WebElement waitforElementLocated(String element, long seconds) {
		 try
		 {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element)));
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
			 return null;
		 }
		 

	    }

	 public static void fluentWait(int seconds,int seconds1,String element) 
	 {
		 try
		 {
	 Wait<WebDriver> fluentWait = new FluentWait<>(driver)
			    .withTimeout(Duration.ofSeconds(seconds))
			    .pollingEvery(Duration.ofSeconds(seconds1))
			    .ignoring(NoSuchElementException.class);

			fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element)));
		 }
		 catch(Exception e)
		 {
			 e.printStackTrace();
		 }
	 }
	
	public void frameid(int index)
	{
		try
		{
		driver.switchTo().frame(index);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void frameelement(WebElement element)
	{
		try
		{
			driver.switchTo().frame(element);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void switchToParentFrame()
	{
		try
		{
		driver.switchTo().parentFrame();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void switchToDefaultContent()
	{
		try
		{
		driver.switchTo().defaultContent();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
		
	public void frameIdorName(String data)
	{
		try
		{
		driver.switchTo().frame(data);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void setText(WebElement element, String data)
	{
		try
		{
			element.sendKeys(data);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void setTextwithEnter(WebElement element, String data)
	
	{
		try
		{
		element.sendKeys(data, Keys.ENTER);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void setText(String data,WebElement element)
	{
		try
		{
		actions.sendKeys(element,data).build().perform();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void mouseover(WebElement element)
	{
		try
		{
		actions.moveToElement(element).build().perform();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void dbclick(WebElement element)
	{
		try
		{
		actions.doubleClick(element).build().perform();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void rightClick(WebElement element)
	{
		try
		{
		actions.contextClick(element).build().perform();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void dragAndDrop(WebElement src, WebElement des)
	{
		try
		{
		actions.dragAndDrop(src, des).build().perform();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void button(WebElement element)
	{
		try
		{
		element.click();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static String retrieveText(WebElement element) {
		try
		{
			String message =element.getText();
			return message;
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
			return null; 
		}
	}
	
	public static String retrieveText(Alert alert)
	{
		try
		{
		String text = alert.getText();
		return text;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	
	public String retrieveAttribute(WebElement element, String attr)
	{
		try
		{
		String attribute = element.getAttribute(attr);
		return attribute;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	public String retrieveCSSValue(WebElement element, String value)
	{
		try
		{
		String cssvalue = element.getCssValue(value);
		return cssvalue;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	public String retrieveArialLabel(WebElement element)
	{
		try
		{
		String arial = element.getAriaRole();
		return arial;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	public void switchToParentWindow(String windowid)
	{
		try
		{
		driver.switchTo().window(windowid);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void switchToChildWindow()
	{
		try
		{
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		for(String ch: child)
		{
			if(!ch.equals(parent))
			{
				driver.switchTo().window(ch);
			}
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void switchToChildWindow(int index)
	{
		try
		{
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		List<String> list = new ArrayList<String>();
		list.addAll(child);
		String windowid =list.get(index);
		if(!windowid.equals(parent))
		{
			driver.switchTo().window(windowid);
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
				
		
	}
	
	public void jsText(WebElement element, String data)
	{
		try
		{
		js.executeScript("arguments[0].setAttribute('value',"+data+");", element);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public static boolean display(WebElement element)
	{
		try
		{
		boolean isdisplayed = element.isDisplayed();
		return isdisplayed;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return false;
		}
		
		
	}
	
	
	public static boolean selected(WebElement element)
	{
		try
		{
		boolean isselected = element.isSelected();
		return isselected;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return selected(null);
		}
	}
	
	public static boolean enabled(WebElement element)
	{
		boolean isenabled = element.isEnabled();
		return isenabled;
	}
	
	
	public void selectByText(WebElement element, String text)
	{
		try
		{
		if(display(element))
		{
		Select select = new Select(element);
		select.selectByVisibleText(text);
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();		
	}
	}
	
	public void selectByIndex(WebElement element, int index)
	{
		try
		{
		if(display(element))
		{
		Select select = new Select(element);
		select.selectByIndex(index);
		}
	}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void selectByValue(WebElement element, String data)
	{
		try
		{
		if(display(element))
		{
		Select select = new Select(element);
		select.selectByValue(data);
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	
	public void sleep(int seconds)
	{
		try {
			Thread.sleep(seconds);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static Alert getalert()
	{
		try
		{
		Alert alert = driver.switchTo().alert();
		return alert;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	public void setText(Alert alert, String data)
	{
		try
		{
		alert.sendKeys(data);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void alertAccept()
	{
		try
		{
		getalert().accept();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public void alertDismiss()
	{
		try
		{
		getalert().dismiss();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public static String alertgetText()
	{
		try
		{
		return retrieveText(getalert());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
		
	}
	
	public void screenShot(String string)
	{
		
	try
	{
	TakesScreenshot ts = (TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	File target = new File(System.getProperty("user.dir")+"\\screenshot\\"+string+".png");
	source.renameTo(target); 
	}
	
	catch(Exception e)
		{
		e.printStackTrace();
		}

	}
}
