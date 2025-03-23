package ui;

import model.Crypto;
import model.CryptoMarket;
import ui.Setup;
 
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class CryptosPanel extends JPanel {
    private static JLabel stocksLabel;
    private Setup setup;
    private CryptoMarket cryptos;
    public static final int CRYPTOS_WIDTH = (int) (CryptoMarketSimulator.WIDTH * 0.6);
    public static final int CRYPTOS_HEIGHT = (int) (CryptoMarketSimulator.HEIGHT * 0.8);
 
    public CryptosPanel(Setup setup, CryptoMarket cryptos) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        stocksLabel = new JLabel("cryptos");
        add(stocksLabel);
        setPreferredSize(new Dimension(CRYPTOS_WIDTH, CRYPTOS_HEIGHT));
        this.setup = setup;
        this.cryptos = cryptos;
        addAllCryptos();
    }
 
    public void addAllCryptos() {
        for (int i = 0; i < cryptos.getCryptoCount(); i++) {
            int x = i * CRYPTOS_WIDTH;
            int y = i * CRYPTOS_HEIGHT;
            add(new CryptoPanel(this, cryptos.getCryptoByIndex(i), x, y));
        }
    }
}
