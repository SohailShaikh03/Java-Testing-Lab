package com.testing.selenium.iframe;

import java.awt.datatransfer.Transferable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {
	public static void main(String[] args) {
		
		WebDriver web = new ChromeDriver();
		web.get("https://the-internet.herokuapp.com/iframe");
	
		try {
			System.out.println("Page Title:"+web.getTitle());
			Thread.sleep(2000);
			
			//1. Locate iframe
			WebElement frame = web.findElement(By.id("mce_0_ifr"));			
			
			//2.switch to iframe
			web.switchTo().frame(frame);
			
			//3. locate editor
            WebElement editor = web.findElement(By.id("tinymce"));
            
            System.out.println("Previous Text:" +editor.getText());
		
            //4. clear and enter text
            editor.clear();
            editor.click();
            editor.sendKeys("Learning Selenium iFrames");
            Thread.sleep(2000);
            
            System.out.println("Updated Text:"+editor.getText());
		
            //5. return to parent
            web.switchTo().defaultContent();
            
            System.out.println("parent page:"+web.getTitle());
            
		}catch(Exception e) {
			
		}finally {
			web.quit();
		}
	
	
	
	
	}
	
	

}
