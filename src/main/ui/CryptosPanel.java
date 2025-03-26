package ui;

import model.Crypto;
import model.CryptoMarket;
import ui.Setup;
import ui.tools.AmountDialog;
 
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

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

    public CryptosPanel(Setup setup, CryptoMarket cryptos, CryptoMarketSimulator cms) {
        setLayout(new BorderLayout(0, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(240, 240, 240));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(240, 240, 240));
        cryptosLabel = new JLabel("Cryptocurrencies");
        cryptosLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titlePanel.add(cryptosLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        // Grid panel for crypto panels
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
 
    public void makeCryptoPanels() {
        for (int i = 0; i < cryptos.getCryptoCount(); i++) {
            CryptoPanel cp = new CryptoPanel(this, cryptos.getCryptoByIndex(i), 0, 0, setup);
            gridPanel.add(cp);
            cpList.add(cp);
        }
    }

    public void updateCryptos(CryptoMarket crm) {
        for (int i = 0; i < cryptos.getCryptoCount(); i++) {
            cpList.get(i).setCrypto(crm.getCryptoByIndex(i));
        }
    }

    public List<CryptoPanel> getCryptoPanelList() {
        return cpList;
    }

    public int chooseAmount() {
        return Integer.valueOf(JOptionPane.showInputDialog(cms,"enter amount: "));
    }
}
