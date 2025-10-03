package org.example.parabank;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import java.util.Random;

public class RegisterTest {
    WebDriver driver;

    @BeforeTest(groups = {"Sanity","Regression"})
    public void registertest() {
        driver = new ChromeDriver();

    }

    @Test(priority=0,groups = {"Sanity","Regression"})
    public void test1() {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        Assertion assertion = new Assertion();
        assertion.assertEquals(driver.getCurrentUrl(), "https://parabank.parasoft.com/parabank/index.htm");
    }

    @Test(priority = 1,dependsOnMethods = {"test1"},groups = {"Sanity","Regression"})
    public void test2() throws InterruptedException {
        WebElement register = driver.findElement(By.xpath("//div[@id='loginPanel']/p[2]/a"));
        register.click();
       // Thread.sleep(10000);
        Assertion assertion = new Assertion();
        assertion.assertTrue(driver.getCurrentUrl().contains("https://parabank.parasoft.com/parabank/register.htm"));

    }

    @Test(priority = 2,dependsOnMethods = {"test1"},groups = {"Sanity","Regression"})
    public void test3() {
        WebElement firstname = driver.findElement(By.xpath("//input[@id='customer.firstName']"));
        firstname.sendKeys("Satya");
        Assertion assertion = new Assertion();
        assertion.assertEquals(firstname.getAttribute("value"), "Satya");
    }

    @Test(priority = 3,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test4() {
        WebElement lastname = driver.findElement(By.xpath("//input[@id='customer.lastName']"));
        lastname.sendKeys("Sree");
        Assertion assertion = new Assertion();
        assertion.assertEquals(lastname.getAttribute("value"), "Sree");
    }

    @Test(priority = 4,dependsOnMethods = {"test1"},groups = {"Regression"})
    public void test5() {
        WebElement address = driver.findElement(By.xpath("//input[@id='customer.address.street']"));
        address.sendKeys("3-6-64");
        Assertion assertion = new Assertion();
        assertion.assertEquals(address.getAttribute("value"), "3-6-64");
    }

    @Test(priority = 5,dependsOnMethods = {"test1"},groups = {"Sanity","Regression"})
    public void test6() {
        WebElement city = driver.findElement(By.xpath("//input[@id='customer.address.city']"));
        city.sendKeys("Karimnagar");
        Assertion assertion = new Assertion();
        assertion.assertEquals(city.getAttribute("value"), "Karimnagar");

    }

    @Test(priority = 6,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test7() {
        WebElement state = driver.findElement(By.xpath("//input[@id='customer.address.state']"));
        state.sendKeys("Telangana");
        Assertion assertion = new Assertion();
        assertion.assertEquals(state.getAttribute("value"), "Telangana");

    }

    @Test(priority = 7,dependsOnMethods = {"test1"},groups = {"Regression"})
    public void test8() {
        WebElement zipcode = driver.findElement(By.xpath("//input[@id='customer.address.zipCode']"));
        zipcode.sendKeys("505001");
        Assertion assertion = new Assertion();
        assertion.assertEquals(zipcode.getAttribute("value"), "505001");
    }

    @Test(priority = 8,dependsOnMethods = {"test1"},groups = {"Sanity","Regression"})
    public void test9() {
        WebElement phone = driver.findElement(By.xpath("//input[@id='customer.phoneNumber']"));
        phone.sendKeys("9059795253");
        Assertion assertion = new Assertion();
        assertion.assertEquals(phone.getAttribute("value"), "9059795253");
    }

    @Test(priority = 9,dependsOnMethods = {"test1"},groups = {"Regression"})
    public void test10() {
        WebElement ssn = driver.findElement(By.xpath("//input[@id='customer.ssn']"));
        ssn.sendKeys("ABC");
        Assertion assertion = new Assertion();
        assertion.assertEquals(ssn.getAttribute("value"), "ABC");
    }
    @Test(priority = 10,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test11() {
        WebElement username = driver.findElement(By.xpath("//input[@id='customer.username']"));
        username.sendKeys("Satyasree" + new Random().ints());
        Assertion assertion = new Assertion();
        assertion.assertTrue(username.getAttribute("value").contains("Satyasree"));
    }
    @Test(priority = 11,dependsOnMethods = {"test1"},groups = {"Regression"})
    public void test12(){
        WebElement password= driver.findElement(By.xpath("//input[@id='customer.password']"));
        password.sendKeys("abc@123");
        Assertion assertion=new Assertion();
        assertion.assertEquals(password.getAttribute("value"),"abc@123");
    }
    @Test(priority = 12,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test13(){
        WebElement confirm= driver.findElement(By.xpath("//input[@id='repeatedPassword']"));
        confirm.sendKeys("abc@123");
        Assertion assertion=new Assertion();
        assertion.assertEquals(confirm.getAttribute("value"),"abc@123");
    }
//    @Test(priority = 13)
//    public void test14(){
//        WebElement registerbutton= driver.findElement(By.xpath("//input[@type='submit']"));
//        registerbutton.click();
//        Assertion assertion=new Assertion();
//        assertion.assertTrue(driver.getCurrentUrl().contains("https://parabank.parasoft.com/parabank/register.htm"));
//    }
    @AfterTest(groups = {"Sanity","Regression"})
    public void test15(){
        driver.quit();
    }
}
