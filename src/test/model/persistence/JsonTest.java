package model.persistence;

import model.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {

    protected void checkUserAccount(UserAccount expected, UserAccount actual) {
        assertEquals(expected.getBalance(), actual.getBalance());
        assertEquals(expected.getUserInvestment(), actual.getUserInvestment());
        assertEquals(expected.getTransactionHistory().getTransactionCount(),
                actual.getTransactionHistory().getTransactionCount());
        assertEquals(expected.getHoldings().getSize(), 
                actual.getHoldings().getSize());
    }

    protected void checkCrypto(Crypto expected, Crypto actual) {
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getPrice(), actual.getPrice());
        assertEquals(expected.getSymbol(), actual.getSymbol());
        assertEquals(expected.getDailyValues(), actual.getDailyValues());
    }
}
