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

// Button that loads last saved market/account data
public class ReloadButton implements ActionListener {
    private Setup setup;
    private static JButton reload;

    // EFFECTS: Creates a new ReloadButton with the given setup
    public ReloadButton(Setup setup, MainMenuPanel mp) {
        reload = new JButton("Reload");
        reload.addActionListener(this);
        this.setup = setup;
    }

     // MODIFIES: setup
    // EFFECTS: Handles the reload button click by refreshing market data
    public void actionPerformed(ActionEvent e) {
        setup.handleReload();
        System.out.println("reload");
    }

    // EFFECTS: Returns the reload button component
    public JButton getButton() {
        return reload;
    }
}
