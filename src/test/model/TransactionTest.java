package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TransactionTest {
    
    private Crypto bitcoin;
    private Transaction buyTransaction;
    private Transaction sellTransaction;

    @BeforeEach
    public void setUp() {
        bitcoin = new Crypto("Bitcoin", "BTC", 50000.0);
        buyTransaction = new Transaction(bitcoin, 0.1, "buy");
        sellTransaction = new Transaction(bitcoin, 0.05, "sell");
    }

    @Test
    public void testConstructor() {
        assertEquals(bitcoin, buyTransaction.getCrypto());
        assertEquals(0.1, buyTransaction.getAmount());
        assertEquals("buy", buyTransaction.getType());

        assertEquals(bitcoin, sellTransaction.getCrypto());
        assertEquals(0.05, sellTransaction.getAmount());
        assertEquals("sell", sellTransaction.getType());
    }

    @Test
    public void testGetTransactionValue() {
        assertEquals(5000.0, buyTransaction.getTransactionValue());
        assertEquals(2500.0, sellTransaction.getTransactionValue());
    }
}
