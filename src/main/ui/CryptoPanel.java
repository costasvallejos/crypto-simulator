package ui;

import model.Crypto;
import ui.Setup;
 
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import ui.tools.BuyButton;
import ui.tools.SellButton;

public class CryptoPanel extends JPanel {
    
    private static JLabel cryptoLabel;
    private CryptosPanel cryptoPanel;
    public static final int CRYPTO_WIDTH = 150;
    public static final int CRYPTO_HEIGHT = 200;
    private Crypto crypto;
    private Setup setup;
    private JLabel cryptoPrice;
    private static JButton viewInfo;
    private static BuyButton buy;
    private static SellButton sell;
 
    public CryptoPanel(CryptosPanel cp, Crypto c, int x, int y, Setup setup) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        cryptoLabel = new JLabel(c.getSymbol());
        cryptoPrice = new JLabel();
        this.setup = setup;
        this.crypto = c;
        cryptoPrice.setText(Double.toString(crypto.getPrice()));
        viewInfo = new JButton("view info");
        buy = new BuyButton(setup, this);
        sell = new SellButton(setup, this);
        add(cryptoLabel);
        add(cryptoPrice);
        add(viewInfo);
        setPreferredSize(new Dimension(CRYPTO_WIDTH, CRYPTO_HEIGHT));
        this.cryptoPanel = cp;
        setLocation(x, y);
    }

    public void setCryptoPriceLabel(Double price) {
        this.cryptoPrice.setText(price.toString());
    }

    public void setCrypto(Crypto c) {
        this.crypto = c;
    }

    public Crypto getCrypto() {
        return crypto;
    }
}
