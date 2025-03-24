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

    public CryptosPanel(Setup setup, CryptoMarket cryptos, CryptoMarketSimulator cms) {
        setBorder(BorderFactory.createLineBorder(Color.black));
        cryptosLabel = new JLabel("cryptos");
        add(cryptosLabel, BorderLayout.NORTH);
        setPreferredSize(new Dimension(CRYPTOS_WIDTH, CRYPTOS_HEIGHT));
        this.setup = setup;
        this.cryptos = cryptos;
        cpList = new ArrayList<>();
        makeCryptoPanels();
        this.cms = cms;
    }
 
    public void makeCryptoPanels() {
        for (int i = 0; i < cryptos.getCryptoCount(); i++) {
            int x = (i % 3) * 200;
            int y = i * 200;
            CryptoPanel cp = new CryptoPanel(this, cryptos.getCryptoByIndex(i), x, y, setup);
            add(cp);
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
