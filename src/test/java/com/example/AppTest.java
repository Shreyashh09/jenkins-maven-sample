package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testGreet() {
        App app = new App();
        assertEquals("Hello, World!", app.greet("World"));
    }

    @Test
    public void testAddPass() {
        App app = new App();
        assertEquals(5, app.add(2, 3));
    }

    @Test
    public void testAddFail() {
        App app = new App();
        // This test is intentionally wrong (2+2 != 5)
        assertEquals(5, app.add(2, 2));
    }
}
