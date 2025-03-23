package ui;

import model.Crypto;
import ui.Setup;
 
import javax.swing.*;
import java.awt.*;

public class CryptoPanel extends JPanel {
    
    private static JLabel cryptoLabel;
    private CryptosPanel cp;
    public static final int CRYPTO_WIDTH = (int) (CryptosPanel.CRYPTOS_WIDTH * (1 / 6));
    public static final int CRYPTO_HEIGHT = (int) (CryptosPanel.CRYPTOS_HEIGHT * (1 / 3));
 
    public CryptoPanel(CryptosPanel cp, Crypto c, int x, int y) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        cryptoLabel = new JLabel(c.getSymbol());
        add(cryptoLabel);
        setPreferredSize(new Dimension(CRYPTO_WIDTH, CRYPTO_HEIGHT));
        this.cp = cp;
        setLocation(x, y);
    }
}
