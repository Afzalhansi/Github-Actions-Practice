package com.practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    @Test
    public void additionWorks() {
        Assert.assertEquals(2 + 3, 5);
    }

    @Test
    public void optionalFailure() {
        Assert.assertFalse(Boolean.getBoolean("fail.demo"), "Forced failure for the demo");
    }
}