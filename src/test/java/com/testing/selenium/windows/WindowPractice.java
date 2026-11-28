package com.testing.selenium.windows;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowPractice {
public static void main(String[] args) {
	
	WebDriver web = new ChromeDriver();
	web.get("https://the-internet.herokuapp.com/windows");
	try {
		//1. Get the current window id
		String parentwindow = web.getWindowHandle();
		System.out.println("Current window id:"+parentwindow);
		Thread.sleep(2000);
		
		//2.click link to open
		web.findElement(By.linkText("Click Here")).click();
		Thread.sleep(2000);
		
		//3. Get all open window ids
		Set<String> allwindows = web.getWindowHandles();
		System.out.println("Total windows"+allwindows.size());
		
		//4.Switch to child window
		for(String window: allwindows) {
			if(!window.equals(parentwindow)) {
				web.switchTo().window(window);
				System.out.println("Child Window Title"+web.getTitle());
			}
		}
		
		//5. Switch to parent
		web.switchTo().window(parentwindow);
		System.out.println("Parent window:"+web.getTitle());
		
	}catch(Exception e) {
		
	}
	finally {
		web.quit();
	}
}
}
