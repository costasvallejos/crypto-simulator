package ui.tools;

import model.Crypto;
import ui.Setup;
import ui.CryptoPanel;
import ui.MainMenuPanel;
import ui.CryptosPanel;
 
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;

public class BuyButton implements ActionListener {
    private Setup setup;
    private static JButton buy;
    private CryptoPanel cryptoPanel;
 
    public BuyButton(Setup setup, CryptoPanel cp) {
        buy = new JButton("Buy");
        buy.addActionListener(this);
        this.setup = setup;
        this.cryptoPanel = cp;
    }

    public void actionPerformed(ActionEvent e) {
        setup.handleBuyCrypto(cryptoPanel.getCrypto());
        System.out.println("buy");
    }

    public JButton getButton() {
        return buy;
    }
}
