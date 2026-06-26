package com.example;
import org.junit.Assert;
import org.junit.Test;

public class AppTest {
    @Test
    public void testAdd(){
        Main m = new Main();
        int result = m.add(3, 4);
        System.out.println("Running test:3+4="+result);
        Assert.assertEquals(7, result);
    }
}
