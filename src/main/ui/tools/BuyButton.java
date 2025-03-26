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

// A button that handles cryptocurrency purchase operations.
public class BuyButton implements ActionListener {
    private Setup setup;
    private static JButton buy;
    private CryptoPanel cryptoPanel;
 
    // EFFECTS: Creates a new BuyButton with the given setup and crypto panel
    public BuyButton(Setup setup, CryptoPanel cp) {
        buy = new JButton("Buy");
        buy.addActionListener(this);
        this.setup = setup;
        this.cryptoPanel = cp;
    }

    // MODIFIES: setup
    // EFFECTS: Handles the buy button click by initiating a cryptocurrency purchase
    public void actionPerformed(ActionEvent e) {
        setup.handleBuyCrypto(cryptoPanel.getCrypto());
        System.out.println("buy");
    }

    // EFFECTS: Returns the buy button component
    public JButton getButton() {
        return buy;
    }
}
