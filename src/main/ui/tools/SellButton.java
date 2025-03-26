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

// A button that handles cryptocurrency sell operations.
public class SellButton implements ActionListener {

    private Setup setup;
    private static JButton sell;
    private CryptoPanel cryptoPanel;

    // EFFECTS: Creates a new SellButton with the given setup and crypto panel
    public SellButton(Setup setup, CryptoPanel cp) {
        sell = new JButton("Sell");
        sell.addActionListener(this);
        this.setup = setup;
        this.cryptoPanel = cp;
    }

     // MODIFIES: setup
    // EFFECTS: Handles the sell button click by initiating a cryptocurrency sale
    public void actionPerformed(ActionEvent e) {
        setup.handleSellCrypto(cryptoPanel.getCrypto());
        System.out.println("sell");
    }

    // EFFECTS: Returns the sell button component
    public JButton getButton() {
        return sell;
    }
}
