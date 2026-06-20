package com.example;

import org.junit.Assert;
import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void testAdd()
    {
        App app = new App();
        int result = app.add(5, 3);
        Assert.assertEquals(8, result);
    }
}