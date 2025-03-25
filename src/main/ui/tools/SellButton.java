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

public class SellButton extends JButton {

    private Setup setup;
    private Crypto crypto;
    private CryptoPanel cp;

    public SellButton(Setup setup, CryptoPanel cp) {
        super("Sell");
        this.setup = setup;
        this.cp = cp;
        this.crypto = cp.getCrypto();
        
        addActionListener(e -> {
            crypto = cp.getCrypto();
            setup.handleSellCrypto(crypto);
            System.out.println("tried to sell " + crypto.getSymbol());
        });
    }
}
