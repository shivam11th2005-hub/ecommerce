
package com.ecommerce.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.ecommerce.Login;
import com.ecommerce.Logout;
import com.ecommerce.Registration;

public class LogoutTest {

    Logout logout;

    @BeforeMethod
    public void setUp() {
        Registration.users.clear();
        Login.loggedIn = false;
        new Registration().register("vivek", "vivek@gmail.com", "pass123");
        logout = new Logout();
    }

    @Test
    public void testLogoutAfterLogin() {
        new Login().login("vivek", "pass123");
        String result = logout.logout();
        Assert.assertEquals(result, "Logout successful");
        Assert.assertFalse(Login.loggedIn);
    }

    @Test
    public void testLogoutWithoutLogin() {
        String result = logout.logout();
        Assert.assertEquals(result, "No user is logged in");
    }
}