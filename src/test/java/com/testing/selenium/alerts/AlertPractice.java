package com.testing.selenium.alerts;



import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPractice {
	public static void main(String[] args) {

		WebDriver web = new ChromeDriver();
		
		System.out.println("------WebAlerts--------");
		
		web.get("https://the-internet.herokuapp.com/javascript_alerts");
		System.out.println("Page Title:" +web.getTitle());
		
		try {
			Thread.sleep(3000);
			
			//1.Click alert button
			web.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
			Alert alt = web.switchTo().alert();
			
			//Read the alert msg
			System.out.println("Alert message:" +alt.getText());
			alt.accept();
			
			
			//2.accept alert
			Thread.sleep(2000);
			web.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
			Alert alt2 = web.switchTo().alert();
			
			System.out.println("Accept Alert Message:" +alt.getText());
			Thread.sleep(2000);
			alt2.accept();
			
			//3. Prompt
			Thread.sleep(2000);
			
			web.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
			Alert alt3 = web.switchTo().alert();
			System.out.println("Prompt message:"+alt3.getText());
			alt3.sendKeys("hello");
			Thread.sleep(2000);
			alt3.accept();
			Thread.sleep(3000);
			
			
			
			
		} catch (Exception e) {
			
		}finally {
			web.quit();
		}
		
	}

}
