//package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.concurrent.TimeUnit;

public class Uzum {

    public static void main (String[] args){
        System.out.println("Hello");
        WebDriver driver = new FirefoxDriver();

        driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
        driver.manage().window().maximize();

        driver.get("https://uzum.uz/uz");
       // driver.findElement(By.xpath("//button[@class='ui-component ui-button show-catalog small']")).click(); //catalog
       // driver.findElement(By.xpath("//div[@class='wrapper-transition']/div[1]//aside[1]/ul[1]/li[4]")).click();
        //driver.findElement(By.xpath("//div[@class='wrapper-transition']/div[1]//aside[1]/ul[1]/li[4]")).click();
        System.out.println("category selected");

        driver.findElement(By.xpath("//div[@class='suggestion-priority']/div[1]/div[2]/div[1]/ul[1]/li[5]")).click();
        driver.findElement(By.xpath("//div[@id= 'category-content']/div[3]/div[3]//a[1]/div[2]//button[1]")).click();
       // driver.findElement(By.xpath("//div[@class='info-container']/div[1]/div[2]/div[1]/div[2]/div[2]/div[1]/div[2]")).click();
        driver.findElement(By.xpath("//div[@class='info-container']/div[1]/div[1]/div[5]")).click();

        System.out.println("Get a watch");

        driver.findElement(By.xpath("//div[@class='sticky-footer']/header[1]/div[2]/div[1]/div[1]/div[2]//input[1]")).sendKeys("soatlar erkaklar uchun");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.findElement(By.xpath("//div[@id='suggests-block-list']/ul[1]/li/div/ul/li[1]")).click();
       // driver.findElement(By.xpath("//div[@id='category-products']/div[7]/a[1]/div[2]//button[1]")).click();
        driver.findElement(By.xpath("//div[@id='category-products']/div[2]/a[1]/div[2]/div[4]/button[1]")).click();
        driver.findElement(By.xpath("//div[@id='product-info']/div[1]/div[1]/div[1]/div[2]/div[2]")).click();
        driver.findElement(By.xpath("//div[@id='product-info']/div[1]/div[5]//button")).click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.findElement(By.xpath("//div[@class='suggestion-priority']/div[1]/div[1]/div[3]//a[@id='cart-button']/div[1]")).click();
        driver.findElement(By.xpath("//div[@class='cart-products-list new-shadow']/div[3]/div[2]/div[2]/div[1]/div[2]/div[5]/div[1]/div[1]/div[1]/button")).click();


        System.out.println("Worked well");

    }
}
