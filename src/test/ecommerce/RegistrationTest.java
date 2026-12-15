
package com.ecommerce.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.ecommerce.Registration;

public class RegistrationTest {

    Registration registration;

    @BeforeMethod
    public void setUp() {
        Registration.users.clear();
        registration = new Registration();
    }

    @Test
    public void testValidRegistration() {
        String result = registration.register("vivek", "vivek@gmail.com", "pass123");
        Assert.assertEquals(result, "Registration successful");
    }

    @Test
    public void testEmptyFields() {
        String result = registration.register("", "", "");
        Assert.assertEquals(result, "All fields are required");
    }

    @Test
    public void testInvalidEmail() {
        String result = registration.register("vivek", "vivekgmail.com", "pass123");
        Assert.assertEquals(result, "Invalid email");
    }

    @Test
    public void testShortPassword() {
        String result = registration.register("vivek", "vivek@gmail.com", "123");
        Assert.assertEquals(result, "Password must be at least 6 characters");
    }

    @Test
    public void testDuplicateUsername() {
        registration.register("vivek", "vivek@gmail.com", "pass123");
        String result = registration.register("vivek", "other@gmail.com", "pass456");
        Assert.assertEquals(result, "Username already exists");
    }
}