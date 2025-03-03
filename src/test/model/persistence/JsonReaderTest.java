package model.persistence;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Crypto;
import model.CryptoMarket;
import model.Holding;
import model.Holdings;
import model.Transaction;
import model.UserAccount;

import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import persistence.JsonReader;

public class JsonReaderTest {
    
    private CryptoMarket originalMarket; 
    private CryptoMarket updatedMarket;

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

        updatedMarket = new CryptoMarket();
        updatedMarket.addCrypto(new Crypto("Bitcoin", "BTC", 51000));
        updatedMarket.addCrypto(new Crypto("Ethereum", "ETH", 3600));
        updatedMarket.addCrypto(new Crypto("Cardano", "ADA", 0.80));
        updatedMarket.addCrypto(new Crypto("Solana", "SOL", 125));
        updatedMarket.addCrypto(new Crypto("Ripple", "XRP", 0.60));
        updatedMarket.addCrypto(new Crypto("Dogecoin", "DOGE", 0.10));
        updatedMarket.addCrypto(new Crypto("Polkadot", "DOT", 7.0));
        updatedMarket.addCrypto(new Crypto("Avalanche", "AVAX", 35));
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
        JsonReader reader = new JsonReader("./data/testReaderEmptyUserAccount.json");
        try {
            UserAccount u = reader.readUserAccount();
            
            assertEquals(0, u.getBalance());  
            assertEquals(0, u.getUserInvestment());  
            assertEquals(0, u.getHoldings().getSize());  
            assertEquals(0, u.getTransactionHistory().getTransactionCount());  
    
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
    
    @SuppressWarnings("methodlength")
    @Test
    void testReaderGeneralUserAccount() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralUserAccount.json");
        try {
            UserAccount user = reader.readUserAccount();
            assertEquals(2000, user.getBalance());
            assertEquals(50000, user.getUserInvestment());
            
            Holdings holdings = user.getHoldings();
            assertEquals(3, holdings.getSize());
                   // Retrieve holdings by index
            Holding h1 = holdings.getHoldingByIndex(0);
            Holding h2 = holdings.getHoldingByIndex(1);
            Holding h3 = holdings.getHoldingByIndex(2);

            // Test the first holding (Bitcoin)
            assertEquals(1, h1.getQuantity());
            assertEquals(45000.00, h1.getCrypto().getPrice());
            assertEquals("Bitcoin", h1.getCrypto().getName());
            assertEquals("BTC", h1.getCrypto().getSymbol());

            // Test the second holding (Ethereum)
            assertEquals(22, h2.getQuantity());
            assertEquals(3000.00, h2.getCrypto().getPrice());
            assertEquals("Ethereum", h2.getCrypto().getName());
            assertEquals("ETH", h2.getCrypto().getSymbol());

            // Test the third holding (Cardano)
            assertEquals(25, h3.getQuantity());
            assertEquals(1.50, h3.getCrypto().getPrice());
            assertEquals("Cardano", h3.getCrypto().getName());
            assertEquals("ADA", h3.getCrypto().getSymbol());

            assertEquals(3, user.getTransactionHistory().getTransactionCount());
            
            Transaction t1 = user.getTransactionHistory().getTransaction(0);
            assertEquals("BTC", t1.getCrypto().getSymbol());
            assertEquals(1, t1.getAmount());
            assertEquals("buy", t1.getType());

            Transaction t2 = user.getTransactionHistory().getTransaction(1);
            assertEquals("ETH", t2.getCrypto().getSymbol());
            assertEquals(22, t2.getAmount());
            assertEquals("buy", t2.getType());

            Transaction t3 = user.getTransactionHistory().getTransaction(2);
            assertEquals("ADA", t3.getCrypto().getSymbol());
            assertEquals(25, t3.getAmount());
            assertEquals("buy", t3.getType());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderCryptoMarketOriginal() {
        JsonReader reader = new JsonReader("./data/testReaderStartingCryptoMarket.json");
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
        JsonReader reader = new JsonReader("./data/testReaderUpdatedCryptoMarket.json");

        try {
            CryptoMarket actualMarket = reader.readCryptoMarket();
            assertEquals(updatedMarket.getMarket().size(), actualMarket.getMarket().size());

            for (int i = 0; i < updatedMarket.getMarket().size(); i++) {
                Crypto expected = updatedMarket.getMarket().get(i);
                Crypto actual = actualMarket.getMarket().get(i);

                assertEquals(expected.getSymbol(), actual.getSymbol());
                assertEquals(expected.getName(), actual.getName());
                assertEquals(expected.getPrice(), actual.getPrice(), 0.001);
            }
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
