package ui;

import model.Crypto;
import ui.Setup;
 
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import ui.tools.BuyButton;
import ui.tools.SellButton;

// A panel that displays individual cryptocurrency information
public class CryptoPanel extends JPanel {
    
    private static JLabel cryptoLabel;
    private CryptosPanel cryptoPanel;
    public static final int CRYPTO_WIDTH = 200;
    public static final int CRYPTO_HEIGHT = 350;
    private Crypto crypto;
    private Setup setup;
    private JLabel cryptoPrice;
    private JLabel priceChangeLabel;
    private static BuyButton buy;
    private static SellButton sell;
    private List<Double> priceHistory;
    private JPanel chartPanel;

    // EFFECTS: Creates a new CryptoPanel with the given cryptocurrency and setup
    @SuppressWarnings("methodlength")
    public CryptoPanel(CryptosPanel cp, Crypto c, int x, int y, Setup setup) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        setBackground(Color.WHITE);
        
        priceHistory = new ArrayList<>();
        priceHistory.add(c.getPrice());
        
        chartPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                int padding = 10;
                
                g2d.setColor(Color.WHITE);
                g2d.fillRect(0, 0, width, height);
                
                if (priceHistory.size() < 2) {
                    return;
                }
                
                double minPrice = priceHistory.stream().mapToDouble(Double::doubleValue).min().orElse(0);
                double maxPrice = priceHistory.stream().mapToDouble(Double::doubleValue).max().orElse(0);
                double priceRange = maxPrice - minPrice;
                
                g2d.setColor(new Color(240, 240, 240));
                for (int i = 0; i <= 4; i++) {
                    int y = padding + (height - 2 * padding) * i / 4;
                    g2d.drawLine(padding, y, width - padding, y);
                }
                
                g2d.setColor(new Color(46, 204, 113));
                g2d.setStroke(new BasicStroke(2));
                
                for (int i = 0; i < priceHistory.size() - 1; i++) {
                    int x1 = padding + (width - 2 * padding) * i / (priceHistory.size() - 1);
                    int x2 = padding + (width - 2 * padding) * (i + 1) / (priceHistory.size() - 1);
                    
                    int y1 = padding 
                            + (int)((height - 2 * padding) * (1 - (priceHistory.get(i) - minPrice) / priceRange));
                    int y2 = padding 
                            + (int)((height - 2 * padding) * (1 - (priceHistory.get(i + 1) - minPrice) / priceRange));
                    
                    g2d.drawLine(x1, y1, x2, y2);
                }
            }
        };
        chartPanel.setPreferredSize(new Dimension(180, 100));
        chartPanel.setBackground(Color.WHITE);
        chartPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        cryptoLabel = new JLabel(c.getSymbol());
        cryptoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cryptoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cryptoPrice = new JLabel();
        cryptoPrice.setFont(new Font("Arial", Font.PLAIN, 16));
        cryptoPrice.setText("$" + String.format("%.3f", c.getPrice()));
        cryptoPrice.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        priceChangeLabel = new JLabel();
        priceChangeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        updatePriceChangeLabel(c.calculateDailyPriceChange());
        priceChangeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        buy = new BuyButton(setup, this);
        JButton buyButton = buy.getButton();
        buyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        buyButton.setMaximumSize(new Dimension(150, 35));
        buyButton.setBackground(new Color(46, 204, 113));
        buyButton.setForeground(Color.WHITE);
        buyButton.setFocusPainted(false);
        buyButton.setBorderPainted(false);
        buyButton.setOpaque(true);
        buyButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buyButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        buyButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                buyButton.setBackground(new Color(46, 204, 113).brighter());
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                buyButton.setBackground(new Color(46, 204, 113));
            }
        });
        
        sell = new SellButton(setup, this);
        JButton sellButton = sell.getButton();
        sellButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        sellButton.setMaximumSize(new Dimension(150, 35));
        sellButton.setBackground(new Color(231, 76, 60));
        sellButton.setForeground(Color.WHITE);
        sellButton.setFocusPainted(false);
        sellButton.setBorderPainted(false);
        sellButton.setOpaque(true);
        sellButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sellButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        sellButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                sellButton.setBackground(new Color(231, 76, 60).brighter());
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                sellButton.setBackground(new Color(231, 76, 60));
            }
        });

        this.setup = setup;
        this.crypto = c;
        this.cryptoPanel = cp;
        
        add(Box.createVerticalStrut(10));
        add(cryptoLabel);
        add(Box.createVerticalStrut(5));
        add(cryptoPrice);
        add(Box.createVerticalStrut(5));
        add(priceChangeLabel);
        add(Box.createVerticalStrut(5));
        add(chartPanel);
        add(Box.createVerticalStrut(15));
        add(buyButton);
        add(Box.createVerticalStrut(5));
        add(sellButton);
        
        setPreferredSize(new Dimension(CRYPTO_WIDTH, CRYPTO_HEIGHT));
        setLocation(x, y);
    }

    // REQUIRES: price >= 0
    // MODIFIES: this
    // EFFECTS: Adds a new price point to the price history and updates the chart
    private void addPricePoint(double price) {
        priceHistory.add(price);
        if (priceHistory.size() > 50) { 
            priceHistory.remove(0);
        }
        chartPanel.repaint();
    }

    // REQUIRES: change is a valid price change percentage
    // MODIFIES: this
    // EFFECTS: Updates the price change label with the formatted value and appropriate color
    private void updatePriceChangeLabel(double change) {
        if (change > 0) {
            priceChangeLabel.setText("+" + String.format("%.3f", change) + "%");
            priceChangeLabel.setForeground(new Color(46, 204, 113));
        } else if (change < 0) {
            priceChangeLabel.setText(String.format("%.3f", change) + "%");
            priceChangeLabel.setForeground(new Color(231, 76, 60));
        } else {
            priceChangeLabel.setText("0.000%");
            priceChangeLabel.setForeground(Color.GRAY);
        }
    }

     // REQUIRES: price >= 0
    // MODIFIES: this
    // EFFECTS: Updates the crypto price label and chart with the new price
    public void setCryptoPriceLabel(Double price) {
        this.cryptoPrice.setText("$" + String.format("%.3f", price));
        updatePriceChangeLabel(crypto.calculateDailyPriceChange());
        addPricePoint(price);
    }

    // MODIFIES: this
    // EFFECTS: Updates the panel with the new cryptocurrency data
    public void setCrypto(Crypto c) {
        this.crypto = c;
        this.cryptoLabel.setText(c.getSymbol());
        this.cryptoPrice.setText("$" + String.format("%.3f", c.getPrice()));
        updatePriceChangeLabel(c.calculateDailyPriceChange());
        priceHistory.clear();
        priceHistory.add(c.getPrice());
        chartPanel.repaint();
    }

    // EFFECTS: Returns the cryptocurrency displayed in this panel
    public Crypto getCrypto() {
        return crypto;
    }
}
