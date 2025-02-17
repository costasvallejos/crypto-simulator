package model;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CryptoMarketTest {
    
    private CryptoMarket market;
    private Crypto bitcoin;
    private Crypto ethereum;

    @BeforeEach
    public void setUp() {
        market = new CryptoMarket();
        bitcoin = new Crypto("Bitcoin", "BTC", 50000.0);
        ethereum = new Crypto("Ethereum", "ETH", 3000.0);
    }

    @Test
    public void testConstructor() {
        assertEquals(0, market.getCryptoCount());
    }

    @Test
    public void testAddCrypto() {
        market.addCrypto(bitcoin);
        assertEquals(1, market.getCryptoCount());
        assertEquals(bitcoin, market.getMarket().get(0));
    }

    @Test
    public void testAddMultipleCryptos() {
        market.addCrypto(bitcoin);
        market.addCrypto(ethereum);
        assertEquals(2, market.getCryptoCount());
        assertEquals(bitcoin, market.getCrypto("BTC"));
        assertEquals(ethereum, market.getCrypto("ETH"));
    }

    @Test
    public void testGetCryptoCaseInsensitive() {
        market.addCrypto(bitcoin);
        assertEquals(bitcoin, market.getCrypto("btc"));
    }

    @Test
    public void testGetCryptoIsThere() {
        market.addCrypto(bitcoin);
        market.addCrypto(ethereum);
        assertEquals(ethereum, market.getCrypto("eth"));
    }

    @Test
    public void testGetCryptoNotThere() {
        market.addCrypto(bitcoin);
        assertNull(market.getCrypto("btm"));
    }
}
