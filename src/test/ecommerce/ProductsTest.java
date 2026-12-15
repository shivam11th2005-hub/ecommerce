
package com.ecommerce.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.ecommerce.Products;

public class ProductsTest {

    Products products;

    @BeforeMethod
    public void setUp() {
        products = new Products();
    }

    @Test
    public void testProductListNotEmpty() {
        Assert.assertTrue(products.getProductCount() > 0);
    }

    @Test
    public void testSearchExistingProduct() {
        Assert.assertEquals(products.searchProduct("Laptop"), 45000.0);
    }

    @Test
    public void testSearchNonExistingProduct() {
        Assert.assertEquals(products.searchProduct("Television"), -1.0);
    }

    @Test
    public void testSearchIgnoreCase() {
        Assert.assertEquals(products.searchProduct("mobile"), 15000.0);
    }
}