package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VisitorTest {
    @Test
    void testIsVIP_True() {
        Visitor visitor = new Visitor("Josh", 11);
        assertTrue(visitor.isVIP());
    }
    @Test
    void testIsVIP_False() {
        Visitor visitor = new Visitor("Josh", 5);
        assertFalse(visitor.isVIP());
    }
    @Test
    void testAddVisit_Added() {
        Visitor visitor = new Visitor("Josh", 11);
        visitor.addVisit();
        assertEquals(12, visitor.getPreviousVisits());
    }
}
