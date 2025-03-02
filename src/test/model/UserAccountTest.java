package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserAccountTest {
    
    private UserAccount account;
    private Crypto bitcoin;
    
    @BeforeEach
    public void setUp() {
        account = new UserAccount(1000.0);
        bitcoin = new Crypto("Bitcoin", "BTC", 50000.0);
    }

    @Test
    public void testConstructor() {
        assertEquals(1000.0, account.getBalance());
        assertEquals(0, account.getTransactionHistory().getTransactionCount());
        assertEquals(0.0, account.getTotalGrowthInPercentage());
        assertEquals(0, account.getHoldings().getSize());
    }
    
    @Test
    public void testDepositOnce() {
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance());
    }
    
    @Test
    public void testDepositTwice() {
        account.deposit(500.0);
        account.deposit(250.0);
        assertEquals(1750.0, account.getBalance());
    }
    
    @Test
    public void testWithdrawWithinBalance() {
        assertTrue(account.withdraw(500.0)); 
        assertEquals(500.0, account.getBalance());
    }
    
    @Test
    public void testWithdrawMoreThanBalance() {
        assertFalse(account.withdraw(1500.0)); 
        assertEquals(1000.0, account.getBalance());
    }
    
    @Test
    public void testWithdrawToZero() {
        assertTrue(account.withdraw(1000.0));
        assertEquals(0.0, account.getBalance());
    }
    
    @Test
    public void testBuyCryptoSuccessful() {
        assertTrue(account.buyCrypto(bitcoin, 0.01));
        assertEquals(500.0, account.getBalance()); 
        assertEquals(1, account.getTransactionHistory().getTransactionCount());
        assertEquals(1000, account.getTotalAccountValue());
    }
    
    @Test
    public void testBuyCryptoInsufficientBalance() {
        assertFalse(account.buyCrypto(bitcoin, 0.1));
        assertEquals(1000.0, account.getBalance()); 
        assertEquals(0, account.getTransactionHistory().getTransactionCount());
    }
    
    @Test
    public void testBuyCryptoExactBalance() {
        assertTrue(account.buyCrypto(bitcoin, 0.02));
        assertEquals(0.0, account.getBalance());
        assertEquals(1, account.getTransactionHistory().getTransactionCount());
        assertEquals(1000.0, account.getTotalAccountValue());
    }
    
    @Test
    public void testSellCryptoSuccessful() {
        account.buyCrypto(bitcoin, 0.01);
        assertTrue(account.sellCrypto(bitcoin, 0.005)); 
        assertEquals(750.0, account.getBalance()); 
        assertEquals(2, account.getTransactionHistory().getTransactionCount());
    }

    @Test
    public void testSellCryptoNotEnoughHoldings() {
        account.buyCrypto(bitcoin, 0.01);
        assertFalse(account.sellCrypto(bitcoin, 0.02)); 
    }
    
    @Test
    public void testSellCryptoExactAmount() {
        account.buyCrypto(bitcoin, 0.01);
        assertTrue(account.sellCrypto(bitcoin, 0.01)); 
        assertEquals(1000, account.getBalance()); 
        assertEquals(2, account.getTransactionHistory().getTransactionCount()); 
    }

    @Test
    public void testSellCryptoNotOwned() {
        Crypto litecoin = new Crypto("Litecoin", "LTC", 1000.0);
        assertFalse(account.sellCrypto(litecoin, 0.5)); 
        assertEquals(1000.0, account.getBalance()); 
        assertEquals(0, account.getTransactionHistory().getTransactionCount()); 
    }
    
    @Test
    public void testAccountGrowthInDollarsNoChange() {
        account.buyCrypto(bitcoin, 0.01);
        assertEquals(0, account.getTotalGrowthInDollars());
    }
    
    @Test
    public void testAccountGrowthInDollarsIncrease() {
        account.buyCrypto(bitcoin, 0.01);
        bitcoin.setPrice(60000.0);
        double expectedDollarGrowth = (0.01 * 60000.0) - (0.01 * 50000.0);
        assertEquals(expectedDollarGrowth, account.getTotalGrowthInDollars());
    }
    
    @Test
    public void testAccountGrowthInDollarsDecrease() {
        account.buyCrypto(bitcoin, 0.01);
        bitcoin.setPrice(40000.0);
        double expectedDollarGrowth = (0.01 * 40000.0) - (0.01 * 50000.0);
        assertEquals(expectedDollarGrowth, account.getTotalGrowthInDollars());
    }
    
    @Test
    public void testAccountGrowthInPercentageNoChange() {
        account.buyCrypto(bitcoin, 0.01);
        assertEquals(0, account.getTotalGrowthInPercentage());
    }
    
    @Test
    public void testAccountGrowthInPercentageIncrease() {
        account.buyCrypto(bitcoin, 0.01);
        double initialTotalValue = account.getTotalAccountValue();
        bitcoin.setPrice(60000.0);
        double expectedPercentageGrowth = (((0.01 * 60000.0) - (0.01 * 50000.0)) / initialTotalValue) * 100;
        assertEquals(expectedPercentageGrowth, account.getTotalGrowthInPercentage());
    }
    
    @Test
    public void testAccountGrowthInPercentageDecrease() {
        account.buyCrypto(bitcoin, 0.01);
        double initialTotalValue = account.getTotalAccountValue();
        bitcoin.setPrice(40000.0);
        double expectedPercentageGrowth = (((0.01 * 40000.0) - (0.01 * 50000.0)) / initialTotalValue) * 100;
        assertEquals(expectedPercentageGrowth, account.getTotalGrowthInPercentage());
    }

    @Test
    public void testAccountGrowthInPercentageDivByZero() {
        account.withdraw(1000);
        assertEquals(0.0, account.getTotalGrowthInPercentage());
    }
    
}
