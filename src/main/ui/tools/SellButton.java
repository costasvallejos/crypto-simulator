package ui.tools;

import model.Crypto;
import ui.Setup;
import ui.MainMenuPanel;
import ui.CryptoPanel;
import ui.CryptosPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;

public class SellButton implements ActionListener {

    private Setup setup;
    private static JButton sell;
    private CryptoPanel cryptoPanel;

    public SellButton(Setup setup, CryptoPanel cp) {
        sell = new JButton("Sell");
        sell.addActionListener(this);
        this.setup = setup;
        this.cryptoPanel = cp;
    }

    public void actionPerformed(ActionEvent e) {
        setup.handleSellCrypto(cryptoPanel.getCrypto());
        System.out.println("sell");
    }

    public JButton getButton() {
        return sell;
    }
}
