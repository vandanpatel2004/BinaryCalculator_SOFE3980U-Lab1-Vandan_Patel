package com.ontariotechu.sofe3980U;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class BinaryTest {

    // AND tests
    @Test
    public void andSameLength() {
        Binary a = new Binary("1100");
        Binary b = new Binary("1010");
        Binary r = Binary.and(a, b);
        assertEquals("1000", r.getValue());
    }
    @Test
    public void andDifferentLength() {
        Binary a = new Binary("1010");
        Binary b = new Binary("11");
        Binary r = Binary.and(a, b);
        assertEquals("10", r.getValue());
    }
    @Test
    public void andWithZero() {
        Binary a = new Binary("0");
        Binary b = new Binary("1010");
        Binary r = Binary.and(a, b);
        assertEquals("0", r.getValue());
    }

    // OR tests
    @Test
    public void orSameLength() {
        Binary a = new Binary("1100");
        Binary b = new Binary("1010");
        Binary r = Binary.or(a, b);
        assertEquals("1110", r.getValue());
    }
    @Test
    public void orDifferentLength() {
        Binary a = new Binary("1010");
        Binary b = new Binary("11");
        Binary r = Binary.or(a, b);
        assertEquals("1011", r.getValue());
    }
    @Test
    public void orWithZero() {
        Binary a = new Binary("0");
        Binary b = new Binary("1010");
        Binary r = Binary.or(a, b);
        assertEquals("1010", r.getValue());
    }

    // Multiplication tests
    @Test
    public void multiplyBasic() {
        Binary a = new Binary("101");
        Binary b = new Binary("11");
        Binary r = Binary.multiply(a, b);
        assertEquals("1111", r.getValue());
    }
    @Test
    public void multiplyWithZero() {
        Binary a = new Binary("0");
        Binary b = new Binary("1010");
        Binary r = Binary.multiply(a, b);
        assertEquals("0", r.getValue());
    }
    @Test
    public void multiplyWithLeadingZeros() {
        Binary a = new Binary("00010");
        Binary b = new Binary("0011");
        Binary r = Binary.multiply(a, b);
        assertEquals("110", r.getValue());
    }
}
