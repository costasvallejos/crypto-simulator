package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import persistence.JsonReader;

public class JsonReaderTest {
    
    private CryptoMarket originalMarket; 

    @BeforeEach
    void setup() {
        originalMarket = new CryptoMarket(); 
        originalMarket.addCrypto(new Crypto("Bitcoin", "BTC", 50000));
        originalMarket.addCrypto(new Crypto("Ethereum", "ETH", 3500));
        originalMarket.addCrypto(new Crypto("Cardano", "ADA", 0.75));
        originalMarket.addCrypto(new Crypto("Solana", "SOL", 120));
        originalMarket.addCrypto(new Crypto("Ripple", "XRP", 0.55));
        originalMarket.addCrypto(new Crypto("Dogecoin", "DOGE", 0.08));
        originalMarket.addCrypto(new Crypto("Polkadot", "DOT", 6.5));
        originalMarket.addCrypto(new Crypto("Avalanche", "AVAX", 30));
    }

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            UserAccount u = reader.readUserAccount();
            fail("IOException expected");
        } catch (IOException e) {
        // pass
        }
    }

    @Test
    void testReaderEmptyUserAccount() {
        JsonReader reader = new JsonReader("./data/testEmptyProfile.json");
        try {
            UserAccount u = reader.readUserAccount();
            
            assertEquals(0, u.getBalance());  
            assertEquals(0, u.getUserInvestment());  
            assertEquals(0, u.getHoldings().size());  
            assertEquals(0, u.getTransactionHistory().size());  
    
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @SuppressWarnings("methodlength")
    @Test
    void testReaderGeneralUserAccount() {
        JsonReader reader = new JsonReader("./data/testUserAccount.json");
        try {
            UserAccount user = reader.readUserAccount();
            assertEquals(2000, user.getBalance());
            assertEquals(50000, user.getUserInvestment());
            
            assertEquals(1, user.getHoldings().get("BTC"));
            assertEquals(22, user.getHoldings().get("ETH"));
            assertEquals(25, user.getHoldings().get("ADA"));
            
            assertEquals(3, user.getTransactionHistory().size());
            Transaction t1 = user.getTransactionHistory().get(0);
            assertEquals("BTC", t1.getCrypto());
            assertEquals(1, t1.getAmount());
            assertEquals("buy", t1.getType());

            Transaction t2 = user.getTransactionHistory().get(1);
            assertEquals("ETH", t2.getCrypto());
            assertEquals(22, t2.getAmount());
            assertEquals("buy", t2.getType());

            Transaction t3 = user.getTransactionHistory().get(2);
            assertEquals("ADA", t3.getCrypto());
            assertEquals(25, t3.getAmount());
            assertEquals("buy", t3.getType());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderCryptoMarketOriginal() {
        JsonReader reader = new JsonReader("./data/testCryptoMarketOriginal.json");
        try {
            CryptoMarket market = reader.readCryptoMarket();
            assertEquals(originalMarket.getMarket().size(), market.getMarket().size());
    
            for (int i = 0; i < originalMarket.getMarket().size(); i++) {
                Crypto expected = originalMarket.getMarket().get(i);
                Crypto actual = originalMarket.getMarket().get(i);
    
                assertEquals(expected.getSymbol(), actual.getSymbol());
                assertEquals(expected.getName(), actual.getName());
                assertEquals(expected.getPrice(), actual.getPrice());
            }
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderUpdatedCryptoMarket() {
        JsonReader reader = new JsonReader("./data/testReaderModifiedCryptoMarket.json");
        try {
            CryptoMarket actualMarket = reader.readCryptoMarket();
            assertEquals(originalMarket.getMarket().size(), actualMarket.getMarket().size());

            for (int i = 0; i < originalMarket.getMarket().size(); i++) {
                Crypto expected = originalMarket.getMarket().get(i);
                Crypto actual = actualMarket.getMarket().get(i);

                assertEquals(expected.getSymbol(), actual.getSymbol());
                assertEquals(expected.getName(), actual.getName());
                assertEquals(expected.getPrice(), actual.getPrice(), 0.001);
                assertEquals(expected.getDailyValues(), actual.getDailyValues());
            }
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }


}
