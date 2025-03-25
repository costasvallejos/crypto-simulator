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

public class BuyButton extends JButton {
    private Setup setup;
    private Crypto crypto;
    private CryptoPanel cp;
 
    public BuyButton(Setup setup, CryptoPanel cp) {
        super("Buy");
        this.setup = setup;
        this.cp = cp;
        this.crypto = cp.getCrypto();
        
        addActionListener(e -> {
            crypto = cp.getCrypto();
            setup.handleBuyCrypto(crypto);
            System.out.println("tried to buy " + crypto.getSymbol());
        });
    }
}
