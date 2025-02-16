package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CryptoTest {

    private Crypto bitcoin;

    @BeforeEach
    public void setUp() {
        bitcoin = new Crypto("BTC", "Bitcoin", 50000.0);
    }

    @Test
    public void testConstructor() {
        assertEquals("BTC", bitcoin.getSymbol());
        assertEquals("Bitcoin", bitcoin.getName());
        assertEquals(50000.0, bitcoin.getPrice());
    }

    @Test
    public void testSetPrice() {
        bitcoin.setPrice(52000.0);
        assertEquals(52000.0, bitcoin.getPrice());
    }
}
