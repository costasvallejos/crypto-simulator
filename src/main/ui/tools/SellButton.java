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
    private Crypto crypto;

    public SellButton(Setup setup, CryptoPanel cp) {
        sell = new JButton("sell");
        sell.addActionListener(this);
        cp.add(sell);
        this.setup = setup;
        this.crypto = cp.getCrypto();
    }

    public void actionPerformed(ActionEvent e) {
        setup.handleSellCrypto(this.crypto);
        System.out.println("tried to sell " + this.crypto.getName());
    }
}
