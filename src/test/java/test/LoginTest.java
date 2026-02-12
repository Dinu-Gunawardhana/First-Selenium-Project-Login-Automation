package test;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();

        String actualText = driver.findElement(By.tagName("h1")).getText();
        String expectedText = "Logged In Successfully";

        Assert.assertEquals(actualText, expectedText);
    }

    //@Test
   // public void invalidLoginTest() {

       // driver.findElement(By.id("username")).sendKeys("wrongUser");
       // driver.findElement(By.id("password")).sendKeys("wrongPass");
      //  driver.findElement(By.id("submit")).click();

       // String errorMessage = driver.findElement(By.id("error")).getText();
       // Assert.assertTrue(errorMessage.contains("Your username is invalid"));
   // }
}

