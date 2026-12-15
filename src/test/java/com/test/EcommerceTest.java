package com.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import com.main.Ecommerce;
import com.main.EcommerceService;

public class EcommerceTest {

    private Ecommerce service = new EcommerceService();

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Test Case Started");
    }

    // Login Test Cases
    @Test
    public void testLogin1() {
        boolean result = service.login("shiv@2027", "2806@07");
        Assert.assertEquals(result, true);
        System.out.println("Valid Login Test Passed");
    }
    @Test
    public void testLogin2() {
        boolean result = service.login("shiv@2027", "shivansh123");
        Assert.assertEquals(result, false);
        System.out.println("Invalid Password Test Passed");
    }
    @Test
    public void testLogin3() {
        boolean result = service.login("vikas", "2806@07");
        Assert.assertEquals(result, false);
        System.out.println("Invalid Username Test Passed");
    }
    @Test
    public void testLogin4() {
        boolean result = service.login("", "");
        Assert.assertEquals(result, false);
        System.out.println("Empty Login Test Passed");
    }

    // Registration Test Cases
    @Test
    public void testRegister1() {
        boolean result = service.register("vikas", "vikas.tech@gmail.com", "vikas@272128");
        Assert.assertEquals(result, true);
        System.out.println("Valid Registration Test Passed");
    }
    @Test
    public void testRegister2() {
        boolean result = service.register("", "", "");
        Assert.assertEquals(result, false);
        System.out.println("Empty Registration Test Passed");
    }
    @Test
    public void testRegister3() {
        boolean result = service.register("shivansh", "shivansh.techgmail.com", "shivansh123");
        Assert.assertEquals(result, false);
        System.out.println("Invalid Email Test Passed");
    }
    @Test
    public void testRegister4() {
        boolean result = service.register("riddhesh", "riddhesh@gmail.com", "123");
        Assert.assertEquals(result, false);
        System.out.println("Short Password Test Passed");
    }

    // Product Test Cases
    @Test
    public void testProduct1() {
        boolean result = service.product(1);
        Assert.assertEquals(result, true);
        System.out.println("Product 1 Test Passed");
    }
    @Test
    public void testProduct2() {
        boolean result = service.product(15);
        Assert.assertEquals(result, true);
        System.out.println("Product 15 Test Passed");
    }
    @Test
    public void testProduct3() {
        boolean result = service.product(30);
        Assert.assertEquals(result, true);
        System.out.println("Product 30 Test Passed");
    }
    @Test
    public void testProduct4() {
        boolean result = service.product(31);
        Assert.assertEquals(result, false);
        System.out.println("Invalid Product Test Passed");
    }

    // Logout Test Cases
    @Test
    public void testLogout1() {
        boolean result = service.logout(true);
        Assert.assertEquals(result, true);
        System.out.println("Valid Logout Test Passed");
    }
    @Test
    public void testLogout2() {
        boolean result = service.logout(false);
        Assert.assertEquals(result, false);
        System.out.println("Invalid Logout Test Passed");
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("Test Case Completed");
        System.out.println("");
    }
}