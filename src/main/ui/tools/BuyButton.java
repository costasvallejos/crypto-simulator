package ui.tools;

import model.Crypto;
import ui.Setup;
import ui.CryptoPanel;
import ui.MainMenuPanel;
import ui.CryptoPanel;
import ui.CryptosPanel;
 
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;

public class BuyButton implements ActionListener {
    private Setup setup;
    private static JButton buy;
    private Crypto crypto;
    private CryptoPanel cp;
 
    public BuyButton(Setup setup, CryptoPanel cp) {
        buy = new JButton("buy");
        buy.addActionListener(this);
        cp.add(buy);
        this.setup = setup;
        crypto = cp.getCrypto();
        this.cp = cp;
    }
 
    public void actionPerformed(ActionEvent e) {
        crypto = cp.getCrypto();
        setup.handleBuyCrypto(crypto);
        System.out.println("tried to buy " + crypto.getSymbol());
    }
}
