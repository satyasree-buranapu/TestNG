package org.example;

//import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class TestNG {
    WebDriver driver;

    @BeforeTest(groups = {"Sanity","Regression"})
    public void beforetest1(){
        driver=new ChromeDriver();

    }
    @Test(priority = 0,groups = {"Sanity","Regression"})
    public void test1(){
        driver.get("https://formy-project.herokuapp.com/form");
        Assertion assertions=new Assertion();
        assertions.assertEquals(driver.getCurrentUrl(),"https://formy-project.herokuapp.com/form");

    }
    @Test(priority = 1,dependsOnMethods = {"test1"},groups = {"Sanity","Regression"},dataProvider = "data")
    public void test2(String name){
        WebElement firstname= driver.findElement(By.xpath("//form/div/div[1]/input[@id='first-name']"));
        firstname.sendKeys(name);
        Assertion assertion=new Assertion();
        assertion.assertEquals(firstname.getAttribute("value"),name);
        firstname.clear();
    }
    @DataProvider(name="data")
    public Object[][] testA(){
        return new Object[][]{new Object[]{"Satya"},new Object[]{"Shubham"}};

    }

    @Test(priority = 2,dependsOnMethods = {"test1"},groups = {"Regression"},dataProvider = "data1")
    public void test3(String name){
        WebElement lastname= driver.findElement(By.xpath("//form/div/div[2]/input[@id='last-name']"));
        lastname.sendKeys(name);
        Assertion assertion=new Assertion();
        assertion.assertEquals(lastname.getAttribute("value"),name);
        lastname.clear();
    }
    @DataProvider(name="data1")
    public Object[][] testB(){
        return new Object[][]{new Object[]{"Sree"},new Object[]{"Khandelwal"}};
    }

    @Test(priority =3,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test4(){
        WebElement jobtitle= driver.findElement(By.xpath("//form/div/div[3]/input[@id='job-title']"));
        jobtitle.sendKeys("Software Engineer");
        Assertion assertion=new Assertion();
        assertion.assertEquals(jobtitle.getAttribute("value"),"Software Engineer");
    }
    @Test(priority=4,dependsOnMethods ={"test1"},groups = {"Regression"})
    public void test5(){
        WebElement highschool= driver.findElement(By.xpath("//form/div/div[4]/div[2]/input[@id='radio-button-1']"));
        highschool.click();
        Assertion assertion=new Assertion();
        assertion.assertTrue(highschool.isSelected());
    }
    @Test(priority = 5,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test6(){
        WebElement female=driver.findElement(By.xpath("//form/div/div[5]/div[3]/input[@id='checkbox-2']"));
        female.click();
        Assertion assertion=new Assertion();
        assertion.assertTrue(female.isSelected());
    }
    @Test(priority=6,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test7(){
        WebElement yearofexperience=driver.findElement(By.xpath("//form/div/div[6]/select[@id='select-menu']"));
        yearofexperience.sendKeys(Keys.ARROW_DOWN);
        yearofexperience.sendKeys(Keys.ARROW_DOWN);
        yearofexperience.sendKeys(Keys.ARROW_DOWN);
        Assertion assertion=new Assertion();
        assertion.assertEquals(yearofexperience.getAttribute("value"),"3");
    }
    @Test(priority = 7,dependsOnMethods = {"test1"},groups = {"Sanity"})
    public void test8(){
        WebElement submit=driver.findElement(By.xpath("//form/div/div[8]/a[@role='button']"));
        submit.click();
        Assertion assertion=new Assertion();
        assertion.assertEquals(driver.getCurrentUrl(),"https://formy-project.herokuapp.com/thanks");
    }
    @AfterTest(groups = {"Sanity","Regression"})
    public void aftertest(){
        driver.quit();
    }

}
