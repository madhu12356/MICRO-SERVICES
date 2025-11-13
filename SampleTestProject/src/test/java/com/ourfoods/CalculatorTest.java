package com.ourfoods;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals; 
import static org.junit.jupiter.api.Assertions.assertThrows; 

@SpringBootTest
public class CalculatorTest {
    
    @Autowired
    Calculator calculator;
    
    @Test
    public void testAddSuccess() {
        int res = calculator.add(10, 10);
        assertEquals(20, res); 
    }
    
    @Test
    public void testSubSuccess() {
    	int res1 = calculator.sub(20, 10);
    	assertEquals(10, res1);
    }
    @Test
    public void testMulSuccess() {
    	int res = calculator.mul(2,3);
    	assertEquals(6, res);
    }
    @Test
    public void testDivsionSuccess() {
    	int res = calculator.div(10, 5);
    	assertEquals(2.0, res);
    }
    @Test
    public void testDivideThowsArithmeticException() {
    	assertThrows(ArithmeticException.class,() -> calculator.div(10, 0));
    }
}
