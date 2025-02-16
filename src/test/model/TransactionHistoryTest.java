package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TransactionHistoryTest {
    
    private TransactionHistory history;
    private Crypto bitcoin;
    private Transaction buyTransaction;
    private Transaction sellTransaction;

    @BeforeEach
    public void setUp() {
        history = new TransactionHistory();
        bitcoin = new Crypto("Bitcoin", "BTC", 50000.0);
        buyTransaction = new Transaction(bitcoin, 1, "buy");
        sellTransaction = new Transaction(bitcoin, 0.5, "sell");
    } 
    
    @Test
    public void testConstructor() {
        assertEquals(0, history.getTransactionCount());
    }

    @Test
    public void testAddTransaction() {
        history.addTransaction(buyTransaction);
        assertEquals(1, history.getTransactionCount());
        assertEquals(buyTransaction, history.getAllTransactions().get(0));
    }

    @Test
    public void testAddMultipleTransactions() {
        history.addTransaction(buyTransaction);
        history.addTransaction(sellTransaction);
        assertEquals(2, history.getTransactionCount());
        assertEquals(buyTransaction, history.getAllTransactions().get(0));
        assertEquals(sellTransaction, history.getAllTransactions().get(1));
    }

    @Test
    public void testGetAllTransactions() {
        history.addTransaction(buyTransaction);
        history.addTransaction(sellTransaction);
        assertEquals(2, history.getAllTransactions().size());
        assertEquals(buyTransaction, history.getAllTransactions().get(0));
        assertEquals(sellTransaction, history.getAllTransactions().get(1));
    }
}
