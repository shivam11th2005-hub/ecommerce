
package com.ecommerce.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.ecommerce.Login;
import com.ecommerce.Registration;

public class LoginTest {

    Login login;

    @BeforeMethod
    public void setUp() {
        Registration.users.clear();
        Login.loggedIn = false;
        new Registration().register("vivek", "vivek@gmail.com", "pass123");
        login = new Login();
    }

    @Test
    public void testValidLogin() {
        String result = login.login("vivek", "pass123");
        Assert.assertEquals(result, "Login successful");
        Assert.assertTrue(Login.loggedIn);
    }

    @Test
    public void testWrongPassword() {
        String result = login.login("vivek", "wrong");
        Assert.assertEquals(result, "Invalid username or password");
    }

    @Test
    public void testWrongUsername() {
        String result = login.login("rahul", "pass123");
        Assert.assertEquals(result, "Invalid username or password");
    }

    @Test
    public void testEmptyCredentials() {
        String result = login.login("", "");
        Assert.assertEquals(result, "Username and password required");
    }
}
