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
    public static final int CRYPTO_WIDTH = 200;
    public static final int CRYPTO_HEIGHT = 250;
    private Crypto crypto;
    private Setup setup;
    private JLabel cryptoPrice;
    private JLabel priceChangeLabel;
    private static BuyButton buy;
    private static SellButton sell;

    @SuppressWarnings("methodlength")
    public CryptoPanel(CryptosPanel cp, Crypto c, int x, int y, Setup setup) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        setBackground(Color.WHITE);
        cryptoLabel = new JLabel(c.getSymbol());
        cryptoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cryptoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cryptoPrice = new JLabel();
        cryptoPrice.setFont(new Font("Arial", Font.PLAIN, 16));
        cryptoPrice.setText("$" + String.format("%.2f", c.getPrice()));
        cryptoPrice.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Price change
        priceChangeLabel = new JLabel();
        priceChangeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        updatePriceChangeLabel(c.calculateDailyPriceChange());
        priceChangeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Buttons   
        buy = new BuyButton(setup, this);
        buy.setAlignmentX(Component.CENTER_ALIGNMENT);
        buy.setMaximumSize(new Dimension(150, 30));
        buy.setBackground(new Color(46, 204, 113));
        buy.setForeground(Color.BLACK);
        buy.setFocusPainted(false);
        buy.setOpaque(true);
        
        sell = new SellButton(setup, this);
        sell.setAlignmentX(Component.CENTER_ALIGNMENT);
        sell.setMaximumSize(new Dimension(150, 30));
        sell.setBackground(new Color(231, 76, 60));
        buy.setForeground(Color.BLACK);
        sell.setFocusPainted(false);
        sell.setOpaque(true);

        this.setup = setup;
        this.crypto = c;
        this.cryptoPanel = cp;
        add(Box.createVerticalStrut(10));
        add(cryptoLabel);
        add(Box.createVerticalStrut(5));
        add(cryptoPrice);
        add(Box.createVerticalStrut(5));
        add(priceChangeLabel);
        add(Box.createVerticalStrut(15));
        add(buy);
        add(Box.createVerticalStrut(5));
        add(sell);
        setPreferredSize(new Dimension(CRYPTO_WIDTH, CRYPTO_HEIGHT));
        setLocation(x, y);
    }

    private void updatePriceChangeLabel(double change) {
        if (change > 0) {
            priceChangeLabel.setText("+" + String.format("%.2f", change) + "%");
            priceChangeLabel.setForeground(new Color(46, 204, 113));
        } else if (change < 0) {
            priceChangeLabel.setText(String.format("%.2f", change) + "%");
            priceChangeLabel.setForeground(new Color(231, 76, 60));
        } else {
            priceChangeLabel.setText("0.00%");
            priceChangeLabel.setForeground(Color.GRAY);
        }
    }

    public void setCryptoPriceLabel(Double price) {
        this.cryptoPrice.setText("$" + String.format("%.2f", price));
        updatePriceChangeLabel(crypto.calculateDailyPriceChange());
    }

    public void setCrypto(Crypto c) {
        this.crypto = c;
        this.cryptoLabel.setText(c.getSymbol());
        this.cryptoPrice.setText("$" + String.format("%.2f", c.getPrice()));
        updatePriceChangeLabel(c.calculateDailyPriceChange());
    }

    public Crypto getCrypto() {
        return crypto;
    }
}
