package com.bnmit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GreatestTest {
    @Test
    void testMainMethod() {
        // Call main multiple times to ensure full instruction coverage
        Greatest.main(new String[]{});
        Greatest.main(new String[]{"test"});
    }
    @Test
void testFindLargest() {

    // Existing
    assertEquals(25, Greatest.findLargest(10, 25, 15));
    assertEquals(50, Greatest.findLargest(50, 20, 30));
    assertEquals(100, Greatest.findLargest(10, 20, 100));

    // Equal cases
    assertEquals(10, Greatest.findLargest(10, 10, 5));
    assertEquals(20, Greatest.findLargest(5, 20, 20));
    assertEquals(30, Greatest.findLargest(30, 10, 30));
    assertEquals(40, Greatest.findLargest(40, 40, 40));

    // Negative
    assertEquals(-1, Greatest.findLargest(-1, -5, -10));

    // Force (a >= b) true but (a >= c) false
    assertEquals(20, Greatest.findLargest(15, 10, 20));

    // Force (a >= b) false but (a >= c) true
    assertEquals(20, Greatest.findLargest(10, 20, 15));

    // Force both conditions false → go to c
    assertEquals(30, Greatest.findLargest(10, 20, 30));
}
}