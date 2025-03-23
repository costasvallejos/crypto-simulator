package ui;

import model.Crypto;
import ui.Setup;
 
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class CryptoPanel extends JPanel {
    
    private static JLabel cryptoLabel;
    private CryptosPanel cryptoPanel;
    public static final int CRYPTO_WIDTH = 150;
    public static final int CRYPTO_HEIGHT = 200;
    private Crypto crypto;
    private JLabel cryptoPrice;
    private static JButton viewInfo;
    private static JButton buy;
    private static JButton sell;
 
    public CryptoPanel(CryptosPanel cp, Crypto c, int x, int y) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        cryptoLabel = new JLabel(c.getSymbol());
        cryptoPrice = new JLabel();
        this.crypto = c;
        cryptoPrice.setText(Double.toString(crypto.getPrice()));
        viewInfo = new JButton("view info");
        buy = new JButton("buy");
        sell = new JButton("sell");
        add(cryptoLabel);
        add(cryptoPrice);
        add(viewInfo);
        add(buy);
        add(sell);
        setPreferredSize(new Dimension(CRYPTO_WIDTH, CRYPTO_HEIGHT));
        this.cryptoPanel = cp;
        setLocation(x, y);
    }

    public void setCryptoPriceLabel(Double price) {
        this.cryptoPrice.setText(price.toString());
    }
}
