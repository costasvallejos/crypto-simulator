package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CryptoTest {

    private Crypto bitcoin;

    @BeforeEach
    public void setUp() {
        bitcoin = new Crypto("Bitcoin", "BTC", 50000.0);
    }

    @Test
    public void testConstructor() {
        assertEquals("BTC", bitcoin.getSymbol());
        assertEquals("Bitcoin", bitcoin.getName());
        assertEquals(50000.0, bitcoin.getPrice());
        assertEquals(1, bitcoin.getDailyValues().size()); 
        assertEquals(50000.0, bitcoin.getDailyValues().get(0));
    }

    @Test
    public void testSetPrice() {
        bitcoin.setPrice(52000.0);
        assertEquals(52000.0, bitcoin.getPrice());
        assertEquals(2, bitcoin.getDailyValues().size());
        assertEquals(50000.0, bitcoin.getDailyValues().get(0));
        assertEquals(52000.0, bitcoin.getDailyValues().get(1));
    }

    @Test
    public void testCalculateDailyPriceChangeSinglePrice() {
        assertEquals(0.0, bitcoin.calculateDailyPriceChange());
    }

    @Test
    public void testCalculateDailyPriceChange() {
        bitcoin.setPrice(52000.0);
        assertEquals(4.0, bitcoin.calculateDailyPriceChange());
    }
}
