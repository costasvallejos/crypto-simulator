package ui;

import model.Crypto;
import model.CryptoMarket;
import ui.Setup;
import ui.tools.AmountDialog;
 
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// A panel that displays a grid of cryptocurrency panels, showing all available cryptocurrencies
// in the market.
public class CryptosPanel extends JPanel {
    private static JLabel cryptosLabel;
    private Setup setup;
    private CryptoMarket cryptos;
    public static final int CRYPTOS_WIDTH = (int) (CryptoMarketSimulator.WIDTH * 600);
    public static final int CRYPTOS_HEIGHT = (int) (CryptoMarketSimulator.HEIGHT * 700);
    private List<CryptoPanel> cpList;
    private AmountDialog amountChooser;
    private CryptoMarketSimulator cms;
    private JPanel gridPanel;

    // EFFECTS: Creates a new CryptosPanel with the given setup, crypto market, and simulator
    public CryptosPanel(Setup setup, CryptoMarket cryptos, CryptoMarketSimulator cms) {
        setLayout(new BorderLayout(0, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(240, 240, 240));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(240, 240, 240));
        cryptosLabel = new JLabel("Cryptocurrencies");
        cryptosLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(cryptosLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        gridPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        gridPanel.setBackground(new Color(240, 240, 240));
        add(gridPanel, BorderLayout.CENTER);
        setPreferredSize(new Dimension(CRYPTOS_WIDTH, CRYPTOS_HEIGHT));
        this.setup = setup;
        this.cryptos = cryptos;
        cpList = new ArrayList<>();
        makeCryptoPanels();
        this.cms = cms;
    }
 
    // MODIFIES: this
    // EFFECTS: Creates and adds panels for each cryptocurrency in the market
    public void makeCryptoPanels() {
        for (int i = 0; i < cryptos.getCryptoCount(); i++) {
            CryptoPanel cp = new CryptoPanel(this, cryptos.getCryptoByIndex(i), 0, 0, setup);
            gridPanel.add(cp);
            cpList.add(cp);
        }
    }

    // MODIFIES: this
    // EFFECTS: Updates all cryptocurrency panels with new market data
    public void updateCryptos(CryptoMarket crm) {
        for (int i = 0; i < cryptos.getCryptoCount(); i++) {
            cpList.get(i).setCrypto(crm.getCryptoByIndex(i));
        }
    }

    // EFFECTS: Returns the list of cryptocurrency panels
    public List<CryptoPanel> getCryptoPanelList() {
        return cpList;
    }

    // MODIFIES: this
    // EFFECTS: Prompts user to enter an amount and returns the entered value
    public int chooseAmount() {
        return Integer.valueOf(JOptionPane.showInputDialog(cms,"enter amount: "));
    }
}
