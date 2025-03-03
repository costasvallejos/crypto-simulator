package model.persistence;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;
import org.junit.jupiter.api.Test;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {
    
    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterUserAccountOriginal() {
        try {
            UserAccount u = new UserAccount(0);
            JsonWriter writer = new JsonWriter("./data/testWriterUserAccountOriginal.json");
            writer.open();
            writer.write(u);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterUserAccountOriginal.json");
            u = reader.readUserAccount();
            assertEquals(0, u.getBalance());
            assertEquals(0, u.getUserInvestment());
        } catch (IOException e) {
            fail("should not have thrown exception");
        }
    }

    @Test
    void testWriterUserAccountModified() {
        try {
            CryptoMarket m = new CryptoMarket();
            Crypto c1 = new Crypto("BTC", "Bitcoin", 50000);
            m.addCrypto(c1);
            UserAccount expected = new UserAccount(270000000);
            expected.buyCrypto(c1, 0.5);
            JsonWriter writer = new JsonWriter("./data/testWriterUserAccountModified.json");
            writer.open();
            writer.write(expected);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterUserAccountModified.json");
            UserAccount actual = reader.readUserAccount();
            checkUserAccount(expected, actual);
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterCryptoMarketOriginal() {
        try {
            CryptoMarket c = new CryptoMarket();
            JsonWriter writer = new JsonWriter("./data/testWriterCryptoMarketOriginal.json");
            writer.open();
            writer.write(c);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterCryptoMarketOriginal.json");
            c = reader.readCryptoMarket();
            assertEquals(0, c.getCryptoCount());
        } catch (IOException e) {
            fail("should not have thrown exception");
        }
    }

    @Test
    void testWriterCryptoMarketModified() {
        try {
            Crypto c1 = new Crypto("BTC", "Bitcoin", 50000);
            Crypto c2 = new Crypto("ETH", "Ethereum", 20);
            CryptoMarket expected = new CryptoMarket();
            expected.addCrypto(c1);
            expected.addCrypto(c2);

            JsonWriter writer = new JsonWriter("./data/testWriterCryptoMarketModified.json");
            writer.open();
            writer.write(expected);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterCryptoMarketModified.json");
            CryptoMarket actual = reader.readCryptoMarket();
            for (int i = 0; i < actual.getCryptoCount(); i++) {
                checkCrypto(expected.getCryptoByIndex(i), actual.getCryptoByIndex(i));
            }
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
